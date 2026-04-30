package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.Inventory;
import com.agricultural.traceability.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/list")
    public Result<List<Inventory>> list() {
        List<Inventory> list = inventoryService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Inventory> getById(@PathVariable Long id) {
        Inventory inventory = inventoryService.getById(id);
        return Result.success(inventory);
    }

    @GetMapping("/warehouse/{warehouseId}")
    public Result<List<Inventory>> listByWarehouseId(@PathVariable Long warehouseId) {
        List<Inventory> list = inventoryService.listByWarehouseId(warehouseId);
        return Result.success(list);
    }

    @GetMapping("/batch/{batchNo}")
    public Result<List<Inventory>> listByBatchNo(@PathVariable String batchNo) {
        List<Inventory> list = inventoryService.listByBatchNo(batchNo);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Inventory inventory) {
        boolean result = inventoryService.saveInventory(inventory);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Inventory inventory) {
        boolean result = inventoryService.updateInventory(inventory);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = inventoryService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}
