package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.WarehouseIn;
import com.agricultural.traceability.service.WarehouseInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouse-in")
@CrossOrigin
public class WarehouseInController {

    @Autowired
    private WarehouseInService warehouseInService;

    @GetMapping("/list")
    public Result<List<WarehouseIn>> list() {
        List<WarehouseIn> list = warehouseInService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<WarehouseIn> getById(@PathVariable Long id) {
        WarehouseIn warehouseIn = warehouseInService.getById(id);
        return Result.success(warehouseIn);
    }

    @GetMapping("/warehouse/{warehouseId}")
    public Result<List<WarehouseIn>> listByWarehouseId(@PathVariable Long warehouseId) {
        List<WarehouseIn> list = warehouseInService.listByWarehouseId(warehouseId);
        return Result.success(list);
    }

    @GetMapping("/batch/{batchNo}")
    public Result<List<WarehouseIn>> listByBatchNo(@PathVariable String batchNo) {
        List<WarehouseIn> list = warehouseInService.listByBatchNo(batchNo);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody WarehouseIn warehouseIn) {
        boolean result = warehouseInService.saveIn(warehouseIn);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody WarehouseIn warehouseIn) {
        boolean result = warehouseInService.updateIn(warehouseIn);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = warehouseInService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }

    @PostMapping("/execute")
    public Result<Map<String, Object>> execute(
            @RequestParam Long warehouseId,
            @RequestParam(required = false) Long archiveId,
            @RequestParam(required = false) Long detectionId,
            @RequestParam(required = false) String batchNo,
            @RequestParam String productName,
            @RequestParam Integer quantity,
            @RequestParam String unit,
            @RequestParam(required = false) String operator) {
        Map<String, Object> result = warehouseInService.warehouseIn(
                warehouseId, archiveId, detectionId, batchNo, productName, quantity, unit, operator);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}