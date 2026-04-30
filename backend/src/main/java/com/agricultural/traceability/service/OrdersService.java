package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.Orders;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface OrdersService extends IService<Orders> {
    List<Orders> listAll();
    Orders getById(Long id);
    boolean saveOrder(Orders order);
    boolean updateOrder(Orders order);
    boolean deleteById(Long id);
    List<Orders> listByStatus(Integer status);
    Map<String, Object> createOrder(String customerName, String customerPhone, String customerAddress, List<Map<String, Object>> items, String remark);
    Map<String, Object> getOrderDetail(Long orderId);
}