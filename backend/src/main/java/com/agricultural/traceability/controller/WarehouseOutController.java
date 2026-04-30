package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.WarehouseOut;
import com.agricultural.traceability.service.WarehouseOutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/warehouse-out")
@CrossOrigin
public class WarehouseOutController {

    @Autowired
    private WarehouseOutService warehouseOutService;

    @GetMapping("/list")
    public Result<List<WarehouseOut>> list() {
        List<WarehouseOut> list = warehouseOutService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<WarehouseOut> getById(@PathVariable Long id) {
        WarehouseOut warehouseOut = warehouseOutService.getById(id);
        return Result.success(warehouseOut);
    }

    @GetMapping("/warehouse/{warehouseId}")
    public Result<List<WarehouseOut>> listByWarehouseId(@PathVariable Long warehouseId) {
        List<WarehouseOut> list = warehouseOutService.listByWarehouseId(warehouseId);
        return Result.success(list);
    }

    @GetMapping("/batch/{batchNo}")
    public Result<List<WarehouseOut>> listByBatchNo(@PathVariable String batchNo) {
        List<WarehouseOut> list = warehouseOutService.listByBatchNo(batchNo);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody WarehouseOut warehouseOut) {
        boolean result = warehouseOutService.saveOut(warehouseOut);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody WarehouseOut warehouseOut) {
        boolean result = warehouseOutService.updateOut(warehouseOut);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = warehouseOutService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }

    @PostMapping("/execute")
    public Result<Map<String, Object>> execute(
            @RequestParam Long warehouseId,
            @RequestParam String batchNo,
            @RequestParam String productName,
            @RequestParam Integer quantity,
            @RequestParam String unit,
            @RequestParam(required = false) String operator,
            @RequestParam(required = false) String destination) {
        Map<String, Object> result = warehouseOutService.warehouseOut(
                warehouseId, batchNo, productName, quantity, unit, operator, destination);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}