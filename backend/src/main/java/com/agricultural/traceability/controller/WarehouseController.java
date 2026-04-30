package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.Warehouse;
import com.agricultural.traceability.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouse")
@CrossOrigin
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @GetMapping("/list")
    public Result<List<Warehouse>> list() {
        List<Warehouse> list = warehouseService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Warehouse> getById(@PathVariable Long id) {
        Warehouse warehouse = warehouseService.getById(id);
        return Result.success(warehouse);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Warehouse warehouse) {
        boolean result = warehouseService.saveWarehouse(warehouse);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Warehouse warehouse) {
        boolean result = warehouseService.updateWarehouse(warehouse);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = warehouseService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}