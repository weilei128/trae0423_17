package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.ProductionRecord;
import com.agricultural.traceability.service.ProductionRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/production-record")
@CrossOrigin
public class ProductionRecordController {

    @Autowired
    private ProductionRecordService productionRecordService;

    @GetMapping("/list")
    public Result<List<ProductionRecord>> list() {
        List<ProductionRecord> list = productionRecordService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<ProductionRecord> getById(@PathVariable Long id) {
        ProductionRecord record = productionRecordService.getById(id);
        return Result.success(record);
    }

    @GetMapping("/archive/{archiveId}")
    public Result<List<ProductionRecord>> listByArchiveId(@PathVariable Long archiveId) {
        List<ProductionRecord> list = productionRecordService.listByArchiveId(archiveId);
        return Result.success(list);
    }

    @GetMapping("/type/{type}")
    public Result<List<ProductionRecord>> listByType(@PathVariable Integer type) {
        List<ProductionRecord> list = productionRecordService.listByType(type);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody ProductionRecord record) {
        boolean result = productionRecordService.saveRecord(record);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody ProductionRecord record) {
        boolean result = productionRecordService.updateRecord(record);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = productionRecordService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}