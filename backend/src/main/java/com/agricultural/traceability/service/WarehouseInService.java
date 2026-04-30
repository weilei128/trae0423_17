package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.WarehouseIn;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WarehouseInService extends IService<WarehouseIn> {
    List<WarehouseIn> listAll();
    WarehouseIn getById(Long id);
    boolean saveIn(WarehouseIn warehouseIn);
    boolean updateIn(WarehouseIn warehouseIn);
    boolean deleteById(Long id);
    List<WarehouseIn> listByWarehouseId(Long warehouseId);
    List<WarehouseIn> listByBatchNo(String batchNo);
    Map<String, Object> warehouseIn(Long warehouseId, Long archiveId, Long detectionId, String batchNo, String productName, Integer quantity, String unit, String operator);
}