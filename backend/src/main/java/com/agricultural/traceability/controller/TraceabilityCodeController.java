package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.TraceabilityCode;
import com.agricultural.traceability.service.TraceabilityCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/traceability-code")
@CrossOrigin
public class TraceabilityCodeController {

    @Autowired
    private TraceabilityCodeService traceabilityCodeService;

    @GetMapping("/list")
    public Result<List<TraceabilityCode>> list() {
        List<TraceabilityCode> list = traceabilityCodeService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<TraceabilityCode> getById(@PathVariable Long id) {
        TraceabilityCode code = traceabilityCodeService.getById(id);
        return Result.success(code);
    }

    @GetMapping("/code/{code}")
    public Result<TraceabilityCode> getByCode(@PathVariable String code) {
        TraceabilityCode traceabilityCode = traceabilityCodeService.getByCode(code);
        return Result.success(traceabilityCode);
    }

    @GetMapping("/batch/{batchNo}")
    public Result<List<TraceabilityCode>> listByBatchNo(@PathVariable String batchNo) {
        List<TraceabilityCode> list = traceabilityCodeService.listByBatchNo(batchNo);
        return Result.success(list);
    }

    @GetMapping("/archive/{archiveId}")
    public Result<List<TraceabilityCode>> listByArchiveId(@PathVariable Long archiveId) {
        List<TraceabilityCode> list = traceabilityCodeService.listByArchiveId(archiveId);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody TraceabilityCode code) {
        boolean result = traceabilityCodeService.saveCode(code);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody TraceabilityCode code) {
        boolean result = traceabilityCodeService.updateCode(code);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = traceabilityCodeService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }

    @PostMapping("/generate")
    public Result<Map<String, Object>> generate(
            @RequestParam Long archiveId,
            @RequestParam(required = false) Long detectionId,
            @RequestParam String productName,
            @RequestParam Integer quantity,
            @RequestParam String unit) {
        Map<String, Object> result = traceabilityCodeService.generateTraceabilityCode(
                archiveId, detectionId, productName, quantity, unit);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }

    @GetMapping("/info/{code}")
    public Result<Map<String, Object>> getTraceabilityInfo(@PathVariable String code) {
        Map<String, Object> result = traceabilityCodeService.getTraceabilityInfo(code);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}