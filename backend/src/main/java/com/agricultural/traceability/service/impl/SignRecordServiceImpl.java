package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.DeliveryOrder;
import com.agricultural.traceability.entity.Orders;
import com.agricultural.traceability.entity.SignRecord;
import com.agricultural.traceability.mapper.DeliveryOrderMapper;
import com.agricultural.traceability.mapper.OrdersMapper;
import com.agricultural.traceability.mapper.SignRecordMapper;
import com.agricultural.traceability.service.SignRecordService;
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
public class SignRecordServiceImpl extends ServiceImpl<SignRecordMapper, SignRecord> implements SignRecordService {

    @Autowired
    private DeliveryOrderMapper deliveryOrderMapper;

    @Autowired
    private OrdersMapper ordersMapper;

    @Override
    public List<SignRecord> listAll() {
        return list();
    }

    @Override
    public SignRecord getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveSign(SignRecord signRecord) {
        if (signRecord.getSignNo() == null) {
            signRecord.setSignNo("SIGN" + System.currentTimeMillis());
        }
        if (signRecord.getSignTime() == null) {
            signRecord.setSignTime(LocalDateTime.now());
        }
        return save(signRecord);
    }

    @Override
    public boolean updateSign(SignRecord signRecord) {
        return updateById(signRecord);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<SignRecord> listByDeliveryId(Long deliveryId) {
        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignRecord::getDeliveryId, deliveryId);
        return list(wrapper);
    }

    @Override
    public List<SignRecord> listByOrderId(Long orderId) {
        LambdaQueryWrapper<SignRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SignRecord::getOrderId, orderId);
        return list(wrapper);
    }

    @Override
    @Transactional
    public Map<String, Object> sign(Long deliveryId, String signPerson, String signRemark) {
        Map<String, Object> result = new HashMap<>();

        DeliveryOrder deliveryOrder = deliveryOrderMapper.selectById(deliveryId);
        if (deliveryOrder == null) {
            result.put("success", false);
            result.put("message", "配送单不存在");
            return result;
        }

        if (deliveryOrder.getStatus() != 2) {
            result.put("success", false);
            result.put("message", "配送单状态不正确，无法签收");
            return result;
        }

        String signNo = "SIGN" + System.currentTimeMillis();

        SignRecord signRecord = new SignRecord();
        signRecord.setSignNo(signNo);
        signRecord.setDeliveryId(deliveryId);
        signRecord.setOrderId(deliveryOrder.getOrderId());
        signRecord.setSignTime(LocalDateTime.now());
        signRecord.setSignPerson(signPerson);
        signRecord.setSignRemark(signRemark);
        save(signRecord);

        deliveryOrder.setStatus(3);
        deliveryOrderMapper.updateById(deliveryOrder);

        Orders order = ordersMapper.selectById(deliveryOrder.getOrderId());
        if (order != null) {
            order.setStatus(3);
            ordersMapper.updateById(order);
        }

        result.put("success", true);
        result.put("signId", signRecord.getId());
        result.put("signNo", signNo);
        result.put("message", "签收成功");

        return result;
    }
}