package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.DetectionRecord;
import com.agricultural.traceability.entity.Inventory;
import com.agricultural.traceability.entity.WarehouseIn;
import com.agricultural.traceability.mapper.DetectionRecordMapper;
import com.agricultural.traceability.mapper.InventoryMapper;
import com.agricultural.traceability.mapper.WarehouseInMapper;
import com.agricultural.traceability.service.WarehouseInService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WarehouseInServiceImpl extends ServiceImpl<WarehouseInMapper, WarehouseIn> implements WarehouseInService {

    @Autowired
    private DetectionRecordMapper detectionRecordMapper;

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public List<WarehouseIn> listAll() {
        return list();
    }

    @Override
    public WarehouseIn getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveIn(WarehouseIn warehouseIn) {
        if (warehouseIn.getInNo() == null) {
            warehouseIn.setInNo("WIN" + System.currentTimeMillis());
        }
        if (warehouseIn.getInDate() == null) {
            warehouseIn.setInDate(LocalDate.now());
        }
        return save(warehouseIn);
    }

    @Override
    public boolean updateIn(WarehouseIn warehouseIn) {
        return updateById(warehouseIn);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<WarehouseIn> listByWarehouseId(Long warehouseId) {
        LambdaQueryWrapper<WarehouseIn> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WarehouseIn::getWarehouseId, warehouseId);
        return list(wrapper);
    }

    @Override
    public List<WarehouseIn> listByBatchNo(String batchNo) {
        LambdaQueryWrapper<WarehouseIn> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WarehouseIn::getBatchNo, batchNo);
        return list(wrapper);
    }

    @Override
    @Transactional
    public Map<String, Object> warehouseIn(Long warehouseId, Long archiveId, Long detectionId, String batchNo, String productName, Integer quantity, String unit, String operator) {
        Map<String, Object> result = new HashMap<>();

        if (detectionId != null) {
            DetectionRecord detection = detectionRecordMapper.selectById(detectionId);
            if (detection == null || detection.getResult() != 1) {
                result.put("success", false);
                result.put("message", "产品检测不合格，无法入库");
                return result;
            }
        }

        String inNo = "WIN" + System.currentTimeMillis();
        String finalBatchNo = batchNo != null ? batchNo : "BATCH" + System.currentTimeMillis();

        WarehouseIn warehouseIn = new WarehouseIn();
        warehouseIn.setInNo(inNo);
        warehouseIn.setWarehouseId(warehouseId);
        warehouseIn.setArchiveId(archiveId);
        warehouseIn.setDetectionId(detectionId);
        warehouseIn.setBatchNo(finalBatchNo);
        warehouseIn.setProductName(productName);
        warehouseIn.setQuantity(quantity);
        warehouseIn.setUnit(unit);
        warehouseIn.setInDate(LocalDate.now());
        warehouseIn.setOperator(operator);
        save(warehouseIn);

        LambdaQueryWrapper<Inventory> inventoryWrapper = new LambdaQueryWrapper<>();
        inventoryWrapper.eq(Inventory::getWarehouseId, warehouseId);
        inventoryWrapper.eq(Inventory::getBatchNo, finalBatchNo);
        Inventory existingInventory = inventoryMapper.selectOne(inventoryWrapper);

        if (existingInventory != null) {
            existingInventory.setQuantity(existingInventory.getQuantity() + quantity);
            inventoryMapper.updateById(existingInventory);
        } else {
            Inventory inventory = new Inventory();
            inventory.setWarehouseId(warehouseId);
            inventory.setBatchNo(finalBatchNo);
            inventory.setProductName(productName);
            inventory.setQuantity(quantity);
            inventory.setUnit(unit);
            inventory.setInDate(LocalDate.now());
            inventory.setStatus(1);
            inventoryMapper.insert(inventory);
        }

        result.put("success", true);
        result.put("inNo", inNo);
        result.put("batchNo", finalBatchNo);
        result.put("message", "入库成功");

        return result;
    }
}