package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.Inventory;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface InventoryService extends IService<Inventory> {
    List<Inventory> listAll();
    Inventory getById(Long id);
    List<Inventory> listByWarehouseId(Long warehouseId);
    List<Inventory> listByBatchNo(String batchNo);
    boolean saveInventory(Inventory inventory);
    boolean updateInventory(Inventory inventory);
    boolean deleteById(Long id);
}
