package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.DeliveryOrder;
import com.agricultural.traceability.entity.Orders;
import com.agricultural.traceability.mapper.DeliveryOrderMapper;
import com.agricultural.traceability.mapper.OrdersMapper;
import com.agricultural.traceability.service.DeliveryOrderService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DeliveryOrderServiceImpl extends ServiceImpl<DeliveryOrderMapper, DeliveryOrder> implements DeliveryOrderService {

    @Autowired
    private OrdersMapper ordersMapper;

    @Override
    public List<DeliveryOrder> listAll() {
        return list();
    }

    @Override
    public DeliveryOrder getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveDelivery(DeliveryOrder deliveryOrder) {
        if (deliveryOrder.getStatus() == null) {
            deliveryOrder.setStatus(1);
        }
        if (deliveryOrder.getDeliveryNo() == null) {
            deliveryOrder.setDeliveryNo("DLV" + System.currentTimeMillis());
        }
        return save(deliveryOrder);
    }

    @Override
    public boolean updateDelivery(DeliveryOrder deliveryOrder) {
        return updateById(deliveryOrder);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<DeliveryOrder> listByOrderId(Long orderId) {
        LambdaQueryWrapper<DeliveryOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DeliveryOrder::getOrderId, orderId);
        return list(wrapper);
    }

    @Override
    public List<DeliveryOrder> listByStatus(Integer status) {
        LambdaQueryWrapper<DeliveryOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DeliveryOrder::getStatus, status);
        return list(wrapper);
    }

    @Override
    @Transactional
    public Map<String, Object> createDelivery(Long orderId, String batchNo, String productName, Integer quantity, String unit, String receiverName, String receiverPhone, String deliveryAddress, String deliveryPerson) {
        Map<String, Object> result = new HashMap<>();

        Orders order = ordersMapper.selectById(orderId);
        if (order == null) {
            result.put("success", false);
            result.put("message", "订单不存在");
            return result;
        }

        if (order.getStatus() != 1) {
            result.put("success", false);
            result.put("message", "订单状态不正确，无法创建配送单");
            return result;
        }

        String deliveryNo = "DLV" + System.currentTimeMillis();

        DeliveryOrder deliveryOrder = new DeliveryOrder();
        deliveryOrder.setDeliveryNo(deliveryNo);
        deliveryOrder.setOrderId(orderId);
        deliveryOrder.setBatchNo(batchNo);
        deliveryOrder.setProductName(productName);
        deliveryOrder.setQuantity(quantity);
        deliveryOrder.setUnit(unit);
        deliveryOrder.setReceiverName(receiverName);
        deliveryOrder.setReceiverPhone(receiverPhone);
        deliveryOrder.setDeliveryAddress(deliveryAddress);
        deliveryOrder.setDeliveryPerson(deliveryPerson);
        deliveryOrder.setStatus(1);
        save(deliveryOrder);

        order.setStatus(2);
        ordersMapper.updateById(order);

        result.put("success", true);
        result.put("deliveryId", deliveryOrder.getId());
        result.put("deliveryNo", deliveryNo);
        result.put("message", "配送单创建成功");

        return result;
    }

    @Override
    @Transactional
    public Map<String, Object> startDelivery(Long deliveryId) {
        Map<String, Object> result = new HashMap<>();

        DeliveryOrder deliveryOrder = getById(deliveryId);
        if (deliveryOrder == null) {
            result.put("success", false);
            result.put("message", "配送单不存在");
            return result;
        }

        if (deliveryOrder.getStatus() != 1) {
            result.put("success", false);
            result.put("message", "配送单状态不正确");
            return result;
        }

        deliveryOrder.setStatus(2);
        deliveryOrder.setDeliveryTime(LocalDateTime.now());
        updateById(deliveryOrder);

        result.put("success", true);
        result.put("message", "开始配送");

        return result;
    }
}