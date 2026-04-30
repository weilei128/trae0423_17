package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.DetectionRecord;
import com.agricultural.traceability.service.DetectionRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detection-record")
@CrossOrigin
public class DetectionRecordController {

    @Autowired
    private DetectionRecordService detectionRecordService;

    @GetMapping("/list")
    public Result<List<DetectionRecord>> list() {
        List<DetectionRecord> list = detectionRecordService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<DetectionRecord> getById(@PathVariable Long id) {
        DetectionRecord record = detectionRecordService.getById(id);
        return Result.success(record);
    }

    @GetMapping("/archive/{archiveId}")
    public Result<List<DetectionRecord>> listByArchiveId(@PathVariable Long archiveId) {
        List<DetectionRecord> list = detectionRecordService.listByArchiveId(archiveId);
        return Result.success(list);
    }

    @GetMapping("/batch/{batchNo}")
    public Result<List<DetectionRecord>> listByBatchNo(@PathVariable String batchNo) {
        List<DetectionRecord> list = detectionRecordService.listByBatchNo(batchNo);
        return Result.success(list);
    }

    @GetMapping("/result/{result}")
    public Result<List<DetectionRecord>> listByResult(@PathVariable Integer result) {
        List<DetectionRecord> list = detectionRecordService.listByResult(result);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody DetectionRecord record) {
        boolean result = detectionRecordService.saveRecord(record);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody DetectionRecord record) {
        boolean result = detectionRecordService.updateRecord(record);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = detectionRecordService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}