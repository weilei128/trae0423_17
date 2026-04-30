package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.DeliveryOrder;
import com.agricultural.traceability.service.DeliveryOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/delivery-order")
@CrossOrigin
public class DeliveryOrderController {

    @Autowired
    private DeliveryOrderService deliveryOrderService;

    @GetMapping("/list")
    public Result<List<DeliveryOrder>> list() {
        List<DeliveryOrder> list = deliveryOrderService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<DeliveryOrder> getById(@PathVariable Long id) {
        DeliveryOrder deliveryOrder = deliveryOrderService.getById(id);
        return Result.success(deliveryOrder);
    }

    @GetMapping("/order/{orderId}")
    public Result<List<DeliveryOrder>> listByOrderId(@PathVariable Long orderId) {
        List<DeliveryOrder> list = deliveryOrderService.listByOrderId(orderId);
        return Result.success(list);
    }

    @GetMapping("/status/{status}")
    public Result<List<DeliveryOrder>> listByStatus(@PathVariable Integer status) {
        List<DeliveryOrder> list = deliveryOrderService.listByStatus(status);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody DeliveryOrder deliveryOrder) {
        boolean result = deliveryOrderService.saveDelivery(deliveryOrder);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody DeliveryOrder deliveryOrder) {
        boolean result = deliveryOrderService.updateDelivery(deliveryOrder);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = deliveryOrderService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }

    @PostMapping("/create")
    public Result<Map<String, Object>> create(
            @RequestParam Long orderId,
            @RequestParam String batchNo,
            @RequestParam String productName,
            @RequestParam Integer quantity,
            @RequestParam String unit,
            @RequestParam String receiverName,
            @RequestParam String receiverPhone,
            @RequestParam String deliveryAddress,
            @RequestParam(required = false) String deliveryPerson) {
        Map<String, Object> result = deliveryOrderService.createDelivery(
                orderId, batchNo, productName, quantity, unit, receiverName, receiverPhone, deliveryAddress, deliveryPerson);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }

    @PostMapping("/start/{deliveryId}")
    public Result<Map<String, Object>> startDelivery(@PathVariable Long deliveryId) {
        Map<String, Object> result = deliveryOrderService.startDelivery(deliveryId);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}