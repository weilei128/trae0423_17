package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.Inventory;
import com.agricultural.traceability.mapper.InventoryMapper;
import com.agricultural.traceability.service.InventoryService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryServiceImpl extends ServiceImpl<InventoryMapper, Inventory> implements InventoryService {

    @Override
    public List<Inventory> listAll() {
        return list();
    }

    @Override
    public Inventory getById(Long id) {
        return super.getById(id);
    }

    @Override
    public List<Inventory> listByWarehouseId(Long warehouseId) {
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Inventory::getWarehouseId, warehouseId);
        return list(wrapper);
    }

    @Override
    public List<Inventory> listByBatchNo(String batchNo) {
        LambdaQueryWrapper<Inventory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Inventory::getBatchNo, batchNo);
        return list(wrapper);
    }

    @Override
    public boolean saveInventory(Inventory inventory) {
        if (inventory.getStatus() == null) {
            inventory.setStatus(1);
        }
        return save(inventory);
    }

    @Override
    public boolean updateInventory(Inventory inventory) {
        return updateById(inventory);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }
}
