package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.Warehouse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface WarehouseService extends IService<Warehouse> {
    List<Warehouse> listAll();
    Warehouse getById(Long id);
    boolean saveWarehouse(Warehouse warehouse);
    boolean updateWarehouse(Warehouse warehouse);
    boolean deleteById(Long id);
}