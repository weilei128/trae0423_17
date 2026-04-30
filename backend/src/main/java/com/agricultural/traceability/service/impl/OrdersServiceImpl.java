package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.OrderItem;
import com.agricultural.traceability.entity.Orders;
import com.agricultural.traceability.mapper.OrderItemMapper;
import com.agricultural.traceability.mapper.OrdersMapper;
import com.agricultural.traceability.service.OrdersService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements OrdersService {

    @Autowired
    private OrderItemMapper orderItemMapper;

    @Override
    public List<Orders> listAll() {
        return list();
    }

    @Override
    public Orders getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveOrder(Orders order) {
        if (order.getStatus() == null) {
            order.setStatus(1);
        }
        if (order.getOrderNo() == null) {
            order.setOrderNo("ORD" + System.currentTimeMillis());
        }
        if (order.getOrderTime() == null) {
            order.setOrderTime(LocalDateTime.now());
        }
        return save(order);
    }

    @Override
    public boolean updateOrder(Orders order) {
        return updateById(order);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<Orders> listByStatus(Integer status) {
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Orders::getStatus, status);
        return list(wrapper);
    }

    @Override
    @Transactional
    public Map<String, Object> createOrder(String customerName, String customerPhone, String customerAddress, List<Map<String, Object>> items, String remark) {
        Map<String, Object> result = new HashMap<>();

        String orderNo = "ORD" + System.currentTimeMillis();

        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Map<String, Object> item : items) {
            Integer quantity = (Integer) item.get("quantity");
            if (quantity == null) {
                quantity = 0;
            }
            
            Object unitPriceObj = item.get("unitPrice");
            if (unitPriceObj == null) {
                unitPriceObj = item.get("price");
            }
            
            BigDecimal unitPrice = BigDecimal.ZERO;
            if (unitPriceObj != null) {
                if (unitPriceObj instanceof BigDecimal) {
                    unitPrice = (BigDecimal) unitPriceObj;
                } else if (unitPriceObj instanceof Integer) {
                    unitPrice = new BigDecimal((Integer) unitPriceObj);
                } else if (unitPriceObj instanceof Long) {
                    unitPrice = new BigDecimal((Long) unitPriceObj);
                } else if (unitPriceObj instanceof Double) {
                    unitPrice = new BigDecimal((Double) unitPriceObj);
                } else {
                    try {
                        unitPrice = new BigDecimal(unitPriceObj.toString());
                    } catch (Exception e) {
                        unitPrice = BigDecimal.ZERO;
                    }
                }
            }
            
            totalAmount = totalAmount.add(unitPrice.multiply(new BigDecimal(quantity)));
        }

        Orders order = new Orders();
        order.setOrderNo(orderNo);
        order.setCustomerName(customerName);
        order.setCustomerPhone(customerPhone);
        order.setCustomerAddress(customerAddress);
        order.setTotalAmount(totalAmount);
        order.setStatus(1);
        order.setOrderTime(LocalDateTime.now());
        order.setRemark(remark);
        save(order);

        for (Map<String, Object> item : items) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(order.getId());
            orderItem.setBatchNo((String) item.get("batchNo"));
            orderItem.setProductName((String) item.get("productName"));
            orderItem.setQuantity((Integer) item.get("quantity"));
            orderItem.setUnit((String) item.get("unit"));

            Object unitPriceObj = item.get("unitPrice");
            if (unitPriceObj == null) {
                unitPriceObj = item.get("price");
            }
            
            BigDecimal unitPrice = BigDecimal.ZERO;
            if (unitPriceObj != null) {
                if (unitPriceObj instanceof BigDecimal) {
                    unitPrice = (BigDecimal) unitPriceObj;
                } else if (unitPriceObj instanceof Integer) {
                    unitPrice = new BigDecimal((Integer) unitPriceObj);
                } else if (unitPriceObj instanceof Long) {
                    unitPrice = new BigDecimal((Long) unitPriceObj);
                } else if (unitPriceObj instanceof Double) {
                    unitPrice = new BigDecimal((Double) unitPriceObj);
                } else {
                    try {
                        unitPrice = new BigDecimal(unitPriceObj.toString());
                    } catch (Exception e) {
                        unitPrice = BigDecimal.ZERO;
                    }
                }
            }
            orderItem.setUnitPrice(unitPrice);

            Integer quantity = (Integer) item.get("quantity");
            if (quantity == null) {
                quantity = 0;
            }
            orderItem.setAmount(unitPrice.multiply(new BigDecimal(quantity)));

            orderItemMapper.insert(orderItem);
        }

        result.put("success", true);
        result.put("orderId", order.getId());
        result.put("orderNo", orderNo);
        result.put("totalAmount", totalAmount);
        result.put("message", "订单创建成功");

        return result;
    }

    @Override
    public Map<String, Object> getOrderDetail(Long orderId) {
        Map<String, Object> result = new HashMap<>();

        Orders order = getById(orderId);
        if (order == null) {
            result.put("success", false);
            result.put("message", "订单不存在");
            return result;
        }

        Map<String, Object> orderInfo = new HashMap<>();
        orderInfo.put("orderId", order.getId());
        orderInfo.put("orderNo", order.getOrderNo());
        orderInfo.put("customerName", order.getCustomerName());
        orderInfo.put("customerPhone", order.getCustomerPhone());
        orderInfo.put("customerAddress", order.getCustomerAddress());
        orderInfo.put("totalAmount", order.getTotalAmount());
        orderInfo.put("status", order.getStatus());
        orderInfo.put("statusName", getStatusName(order.getStatus()));
        orderInfo.put("orderTime", order.getOrderTime());
        orderInfo.put("remark", order.getRemark());
        result.put("order", orderInfo);

        LambdaQueryWrapper<OrderItem> itemWrapper = new LambdaQueryWrapper<>();
        itemWrapper.eq(OrderItem::getOrderId, orderId);
        List<OrderItem> orderItems = orderItemMapper.selectList(itemWrapper);

        List<Map<String, Object>> itemList = new ArrayList<>();
        for (OrderItem item : orderItems) {
            Map<String, Object> itemMap = new HashMap<>();
            itemMap.put("id", item.getId());
            itemMap.put("batchNo", item.getBatchNo());
            itemMap.put("productName", item.getProductName());
            itemMap.put("quantity", item.getQuantity());
            itemMap.put("unit", item.getUnit());
            itemMap.put("unitPrice", item.getUnitPrice());
            itemMap.put("amount", item.getAmount());
            itemList.add(itemMap);
        }
        result.put("items", itemList);

        result.put("success", true);
        return result;
    }

    private String getStatusName(Integer status) {
        if (status == null) return "";
        switch (status) {
            case 1: return "待配送";
            case 2: return "配送中";
            case 3: return "已完成";
            case 4: return "已取消";
            default: return "";
        }
    }
}