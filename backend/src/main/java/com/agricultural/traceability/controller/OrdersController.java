package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.Orders;
import com.agricultural.traceability.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrdersController {

    @Autowired
    private OrdersService ordersService;

    @GetMapping("/list")
    public Result<List<Orders>> list() {
        List<Orders> list = ordersService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Orders> getById(@PathVariable Long id) {
        Orders order = ordersService.getById(id);
        return Result.success(order);
    }

    @GetMapping("/status/{status}")
    public Result<List<Orders>> listByStatus(@PathVariable Integer status) {
        List<Orders> list = ordersService.listByStatus(status);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Orders order) {
        boolean result = ordersService.saveOrder(order);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Orders order) {
        boolean result = ordersService.updateOrder(order);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = ordersService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }

    @PostMapping("/create")
    public Result<Map<String, Object>> create(@RequestBody Map<String, Object> request) {
        String customerName = (String) request.get("customerName");
        String customerPhone = (String) request.get("customerPhone");
        String customerAddress = (String) request.get("customerAddress");
        String remark = (String) request.get("remark");
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> items = (List<Map<String, Object>>) request.get("items");

        Map<String, Object> result = ordersService.createOrder(
                customerName, customerPhone, customerAddress, items, remark);

        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }

    @GetMapping("/detail/{orderId}")
    public Result<Map<String, Object>> getDetail(@PathVariable Long orderId) {
        Map<String, Object> result = ordersService.getOrderDetail(orderId);
        if (Boolean.TRUE.equals(result.get("success"))) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}