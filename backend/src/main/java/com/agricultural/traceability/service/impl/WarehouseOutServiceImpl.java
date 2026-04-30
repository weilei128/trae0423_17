package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.Inventory;
import com.agricultural.traceability.entity.WarehouseOut;
import com.agricultural.traceability.mapper.InventoryMapper;
import com.agricultural.traceability.mapper.WarehouseOutMapper;
import com.agricultural.traceability.service.WarehouseOutService;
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
public class WarehouseOutServiceImpl extends ServiceImpl<WarehouseOutMapper, WarehouseOut> implements WarehouseOutService {

    @Autowired
    private InventoryMapper inventoryMapper;

    @Override
    public List<WarehouseOut> listAll() {
        return list();
    }

    @Override
    public WarehouseOut getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveOut(WarehouseOut warehouseOut) {
        if (warehouseOut.getOutNo() == null) {
            warehouseOut.setOutNo("WOUT" + System.currentTimeMillis());
        }
        if (warehouseOut.getOutDate() == null) {
            warehouseOut.setOutDate(LocalDate.now());
        }
        return save(warehouseOut);
    }

    @Override
    public boolean updateOut(WarehouseOut warehouseOut) {
        return updateById(warehouseOut);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<WarehouseOut> listByWarehouseId(Long warehouseId) {
        LambdaQueryWrapper<WarehouseOut> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WarehouseOut::getWarehouseId, warehouseId);
        return list(wrapper);
    }

    @Override
    public List<WarehouseOut> listByBatchNo(String batchNo) {
        LambdaQueryWrapper<WarehouseOut> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(WarehouseOut::getBatchNo, batchNo);
        return list(wrapper);
    }

    @Override
    @Transactional
    public Map<String, Object> warehouseOut(Long warehouseId, String batchNo, String productName, Integer quantity, String unit, String operator, String destination) {
        Map<String, Object> result = new HashMap<>();

        LambdaQueryWrapper<Inventory> inventoryWrapper = new LambdaQueryWrapper<>();
        inventoryWrapper.eq(Inventory::getWarehouseId, warehouseId);
        inventoryWrapper.eq(Inventory::getBatchNo, batchNo);
        inventoryWrapper.eq(Inventory::getStatus, 1);
        Inventory inventory = inventoryMapper.selectOne(inventoryWrapper);

        if (inventory == null) {
            result.put("success", false);
            result.put("message", "库存不存在");
            return result;
        }

        if (inventory.getQuantity() < quantity) {
            result.put("success", false);
            result.put("message", "库存不足，当前库存: " + inventory.getQuantity());
            return result;
        }

        String outNo = "WOUT" + System.currentTimeMillis();

        WarehouseOut warehouseOut = new WarehouseOut();
        warehouseOut.setOutNo(outNo);
        warehouseOut.setWarehouseId(warehouseId);
        warehouseOut.setBatchNo(batchNo);
        warehouseOut.setProductName(productName);
        warehouseOut.setQuantity(quantity);
        warehouseOut.setUnit(unit);
        warehouseOut.setOutDate(LocalDate.now());
        warehouseOut.setOperator(operator);
        warehouseOut.setDestination(destination);
        save(warehouseOut);

        int remainingQuantity = inventory.getQuantity() - quantity;
        if (remainingQuantity <= 0) {
            inventory.setStatus(2);
            inventory.setQuantity(0);
        } else {
            inventory.setQuantity(remainingQuantity);
        }
        inventoryMapper.updateById(inventory);

        result.put("success", true);
        result.put("outNo", outNo);
        result.put("remainingQuantity", remainingQuantity);
        result.put("message", "出库成功");

        return result;
    }
}