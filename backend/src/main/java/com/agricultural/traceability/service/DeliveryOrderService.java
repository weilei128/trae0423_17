package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.DeliveryOrder;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface DeliveryOrderService extends IService<DeliveryOrder> {
    List<DeliveryOrder> listAll();
    DeliveryOrder getById(Long id);
    boolean saveDelivery(DeliveryOrder deliveryOrder);
    boolean updateDelivery(DeliveryOrder deliveryOrder);
    boolean deleteById(Long id);
    List<DeliveryOrder> listByOrderId(Long orderId);
    List<DeliveryOrder> listByStatus(Integer status);
    Map<String, Object> createDelivery(Long orderId, String batchNo, String productName, Integer quantity, String unit, String receiverName, String receiverPhone, String deliveryAddress, String deliveryPerson);
    Map<String, Object> startDelivery(Long deliveryId);
}