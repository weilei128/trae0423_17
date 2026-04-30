package com.agricultural.traceability.service.impl;

import cn.hutool.core.util.IdUtil;
import com.agricultural.traceability.entity.*;
import com.agricultural.traceability.mapper.*;
import com.agricultural.traceability.service.TraceabilityCodeService;
import com.agricultural.traceability.util.QRCodeUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TraceabilityCodeServiceImpl extends ServiceImpl<TraceabilityCodeMapper, TraceabilityCode> implements TraceabilityCodeService {

    @Autowired
    private PlantingArchiveMapper plantingArchiveMapper;

    @Autowired
    private PlotMapper plotMapper;

    @Autowired
    private VarietyMapper varietyMapper;

    @Autowired
    private FarmerMapper farmerMapper;

    @Autowired
    private ProductionRecordMapper productionRecordMapper;

    @Autowired
    private DetectionRecordMapper detectionRecordMapper;

    @Autowired
    private WarehouseInMapper warehouseInMapper;

    @Autowired
    private WarehouseOutMapper warehouseOutMapper;

    @Autowired
    private OrdersMapper ordersMapper;

    @Autowired
    private DeliveryOrderMapper deliveryOrderMapper;

    @Override
    public List<TraceabilityCode> listAll() {
        return list();
    }

    @Override
    public TraceabilityCode getById(Long id) {
        return super.getById(id);
    }

    @Override
    public TraceabilityCode getByCode(String code) {
        LambdaQueryWrapper<TraceabilityCode> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TraceabilityCode::getCode, code);
        return getOne(wrapper);
    }

    @Override
    public boolean saveCode(TraceabilityCode code) {
        if (code.getStatus() == null) {
            code.setStatus(1);
        }
        if (code.getGenerateTime() == null) {
            code.setGenerateTime(LocalDateTime.now());
        }
        return save(code);
    }

    @Override
    public boolean updateCode(TraceabilityCode code) {
        return updateById(code);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<TraceabilityCode> listByBatchNo(String batchNo) {
        LambdaQueryWrapper<TraceabilityCode> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TraceabilityCode::getBatchNo, batchNo);
        return list(wrapper);
    }

    @Override
    public List<TraceabilityCode> listByArchiveId(Long archiveId) {
        LambdaQueryWrapper<TraceabilityCode> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TraceabilityCode::getArchiveId, archiveId);
        return list(wrapper);
    }

    @Override
    @Transactional
    public Map<String, Object> generateTraceabilityCode(Long archiveId, Long detectionId, String productName, Integer quantity, String unit) {
        Map<String, Object> result = new HashMap<>();

        String batchNo = "BATCH" + System.currentTimeMillis();
        String code = "TRC" + IdUtil.simpleUUID().toUpperCase();

        String traceabilityUrl = "http://localhost:10027/traceability?code=" + code;

        try {
            byte[] qrCodeBytes = QRCodeUtil.generateQRCode(traceabilityUrl);
            String qrCodeBase64 = Base64.getEncoder().encodeToString(qrCodeBytes);

            TraceabilityCode traceabilityCode = new TraceabilityCode();
            traceabilityCode.setCode(code);
            traceabilityCode.setBatchNo(batchNo);
            traceabilityCode.setArchiveId(archiveId);
            traceabilityCode.setDetectionId(detectionId);
            traceabilityCode.setProductName(productName);
            traceabilityCode.setQuantity(quantity);
            traceabilityCode.setUnit(unit);
            traceabilityCode.setStatus(1);
            traceabilityCode.setGenerateTime(LocalDateTime.now());

            save(traceabilityCode);

            result.put("success", true);
            result.put("code", code);
            result.put("batchNo", batchNo);
            result.put("qrCodeBase64", qrCodeBase64);
            result.put("traceabilityUrl", traceabilityUrl);

        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "生成二维码失败: " + e.getMessage());
        }

        return result;
    }

    @Override
    public Map<String, Object> getTraceabilityInfo(String code) {
        Map<String, Object> result = new HashMap<>();

        TraceabilityCode traceabilityCode = getByCode(code);
        if (traceabilityCode == null) {
            result.put("success", false);
            result.put("message", "溯源码不存在");
            return result;
        }

        result.put("code", traceabilityCode.getCode());
        result.put("batchNo", traceabilityCode.getBatchNo());
        result.put("productName", traceabilityCode.getProductName());
        result.put("quantity", traceabilityCode.getQuantity());
        result.put("unit", traceabilityCode.getUnit());
        result.put("generateTime", traceabilityCode.getGenerateTime());

        if (traceabilityCode.getArchiveId() != null) {
            PlantingArchive archive = plantingArchiveMapper.selectById(traceabilityCode.getArchiveId());
            if (archive != null) {
                Map<String, Object> archiveInfo = new HashMap<>();
                archiveInfo.put("archiveNo", archive.getArchiveNo());
                archiveInfo.put("plantingDate", archive.getPlantingDate());
                archiveInfo.put("expectedHarvestDate", archive.getExpectedHarvestDate());
                archiveInfo.put("actualHarvestDate", archive.getActualHarvestDate());
                archiveInfo.put("status", archive.getStatus());

                if (archive.getPlotId() != null) {
                    Plot plot = plotMapper.selectById(archive.getPlotId());
                    if (plot != null) {
                        Map<String, Object> plotInfo = new HashMap<>();
                        plotInfo.put("plotNo", plot.getPlotNo());
                        plotInfo.put("name", plot.getName());
                        plotInfo.put("area", plot.getArea());
                        plotInfo.put("location", plot.getLocation());
                        plotInfo.put("soilType", plot.getSoilType());
                        archiveInfo.put("plot", plotInfo);
                    }
                }

                if (archive.getVarietyId() != null) {
                    Variety variety = varietyMapper.selectById(archive.getVarietyId());
                    if (variety != null) {
                        Map<String, Object> varietyInfo = new HashMap<>();
                        varietyInfo.put("varietyNo", variety.getVarietyNo());
                        varietyInfo.put("name", variety.getName());
                        varietyInfo.put("category", variety.getCategory());
                        varietyInfo.put("growthCycle", variety.getGrowthCycle());
                        varietyInfo.put("description", variety.getDescription());
                        archiveInfo.put("variety", varietyInfo);
                    }
                }

                if (archive.getFarmerId() != null) {
                    Farmer farmer = farmerMapper.selectById(archive.getFarmerId());
                    if (farmer != null) {
                        Map<String, Object> farmerInfo = new HashMap<>();
                        farmerInfo.put("name", farmer.getName());
                        farmerInfo.put("phone", farmer.getPhone());
                        farmerInfo.put("address", farmer.getAddress());
                        archiveInfo.put("farmer", farmerInfo);
                    }
                }

                result.put("plantingArchive", archiveInfo);

                LambdaQueryWrapper<ProductionRecord> recordWrapper = new LambdaQueryWrapper<>();
                recordWrapper.eq(ProductionRecord::getArchiveId, archive.getId());
                recordWrapper.orderByAsc(ProductionRecord::getOperationDate);
                List<ProductionRecord> productionRecords = productionRecordMapper.selectList(recordWrapper);

                List<Map<String, Object>> productionList = new ArrayList<>();
                for (ProductionRecord record : productionRecords) {
                    Map<String, Object> recordMap = new HashMap<>();
                    recordMap.put("type", record.getType());
                    recordMap.put("typeName", getTypeName(record.getType()));
                    recordMap.put("operationDate", record.getOperationDate());
                    recordMap.put("productName", record.getProductName());
                    recordMap.put("dosage", record.getDosage());
                    recordMap.put("method", record.getMethod());
                    recordMap.put("operator", record.getOperator());
                    recordMap.put("remark", record.getRemark());
                    productionList.add(recordMap);
                }
                result.put("productionRecords", productionList);
            }
        }

        if (traceabilityCode.getDetectionId() != null) {
            DetectionRecord detection = detectionRecordMapper.selectById(traceabilityCode.getDetectionId());
            if (detection != null) {
                Map<String, Object> detectionInfo = new HashMap<>();
                detectionInfo.put("detectionNo", detection.getDetectionNo());
                detectionInfo.put("detectionDate", detection.getDetectionDate());
                detectionInfo.put("detectionOrg", detection.getDetectionOrg());
                detectionInfo.put("detectionItems", detection.getDetectionItems());
                detectionInfo.put("result", detection.getResult());
                detectionInfo.put("resultName", detection.getResult() == 1 ? "合格" : "不合格");
                detectionInfo.put("reportUrl", detection.getReportUrl());
                result.put("detectionRecord", detectionInfo);
            }
        }

        if (traceabilityCode.getBatchNo() != null) {
            LambdaQueryWrapper<WarehouseIn> inWrapper = new LambdaQueryWrapper<>();
            inWrapper.eq(WarehouseIn::getBatchNo, traceabilityCode.getBatchNo());
            WarehouseIn warehouseIn = warehouseInMapper.selectOne(inWrapper);
            if (warehouseIn != null) {
                Map<String, Object> warehouseInInfo = new HashMap<>();
                warehouseInInfo.put("inNo", warehouseIn.getInNo());
                warehouseInInfo.put("inDate", warehouseIn.getInDate());
                warehouseInInfo.put("quantity", warehouseIn.getQuantity());
                warehouseInInfo.put("operator", warehouseIn.getOperator());
                result.put("warehouseIn", warehouseInInfo);
            }

            LambdaQueryWrapper<WarehouseOut> outWrapper = new LambdaQueryWrapper<>();
            outWrapper.eq(WarehouseOut::getBatchNo, traceabilityCode.getBatchNo());
            WarehouseOut warehouseOut = warehouseOutMapper.selectOne(outWrapper);
            if (warehouseOut != null) {
                Map<String, Object> warehouseOutInfo = new HashMap<>();
                warehouseOutInfo.put("outNo", warehouseOut.getOutNo());
                warehouseOutInfo.put("outDate", warehouseOut.getOutDate());
                warehouseOutInfo.put("quantity", warehouseOut.getQuantity());
                warehouseOutInfo.put("operator", warehouseOut.getOperator());
                warehouseOutInfo.put("destination", warehouseOut.getDestination());
                result.put("warehouseOut", warehouseOutInfo);
            }
        }

        result.put("success", true);
        return result;
    }

    private String getTypeName(Integer type) {
        if (type == null) return "";
        switch (type) {
            case 1: return "施肥";
            case 2: return "用药";
            case 3: return "灌溉";
            default: return "";
        }
    }
}