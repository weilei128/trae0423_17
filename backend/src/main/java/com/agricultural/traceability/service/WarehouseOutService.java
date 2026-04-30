package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.WarehouseOut;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface WarehouseOutService extends IService<WarehouseOut> {
    List<WarehouseOut> listAll();
    WarehouseOut getById(Long id);
    boolean saveOut(WarehouseOut warehouseOut);
    boolean updateOut(WarehouseOut warehouseOut);
    boolean deleteById(Long id);
    List<WarehouseOut> listByWarehouseId(Long warehouseId);
    List<WarehouseOut> listByBatchNo(String batchNo);
    Map<String, Object> warehouseOut(Long warehouseId, String batchNo, String productName, Integer quantity, String unit, String operator, String destination);
}