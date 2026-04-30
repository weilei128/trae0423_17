package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.Warehouse;
import com.agricultural.traceability.mapper.WarehouseMapper;
import com.agricultural.traceability.service.WarehouseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WarehouseServiceImpl extends ServiceImpl<WarehouseMapper, Warehouse> implements WarehouseService {

    @Override
    public List<Warehouse> listAll() {
        return list();
    }

    @Override
    public Warehouse getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveWarehouse(Warehouse warehouse) {
        if (warehouse.getStatus() == null) {
            warehouse.setStatus(1);
        }
        if (warehouse.getWarehouseNo() == null) {
            warehouse.setWarehouseNo("WH" + System.currentTimeMillis());
        }
        return save(warehouse);
    }

    @Override
    public boolean updateWarehouse(Warehouse warehouse) {
        return updateById(warehouse);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }
}