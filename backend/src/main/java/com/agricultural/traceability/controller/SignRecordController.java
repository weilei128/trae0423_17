package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.SignRecord;
import com.agricultural.traceability.service.SignRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/sign-record")
@CrossOrigin
public class SignRecordController {

    @Autowired
    private SignRecordService signRecordService;

    @GetMapping("/list")
    public Result<List<SignRecord>> list() {
        List<SignRecord> list = signRecordService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<SignRecord> getById(@PathVariable Long id) {
        SignRecord signRecord = signRecordService.getById(id);
        return Result.success(signRecord);
    }

    @GetMapping("/delivery/{deliveryId}")
    public Result<List<SignRecord>> listByDeliveryId(@PathVariable Long deliveryId) {
        List<SignRecord> list = signRecordService.listByDeliveryId(deliveryId);
        return Result.success(list);
    }

    @GetMapping("/order/{orderId}")
    public Result<List<SignRecord>> listByOrderId(@PathVariable Long orderId) {
        List<SignRecord> list = signRecordService.listByOrderId(orderId);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody SignRecord signRecord) {
        boolean result = signRecordService.saveSign(signRecord);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody SignRecord signRecord) {
        boolean result = signRecordService.updateSign(signRecord);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = signRecordService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }

    @PostMapping("/sign")
    public Result<Map<String, Object>> sign(
            @RequestParam Long deliveryId,
            @RequestParam String signPerson,
            @RequestParam(required = false) String signRemark) {
        Map<String, Object> result = signRecordService.sign(deliveryId, signPerson, signRemark);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}