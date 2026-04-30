package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.SignRecord;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface SignRecordService extends IService<SignRecord> {
    List<SignRecord> listAll();
    SignRecord getById(Long id);
    boolean saveSign(SignRecord signRecord);
    boolean updateSign(SignRecord signRecord);
    boolean deleteById(Long id);
    List<SignRecord> listByDeliveryId(Long deliveryId);
    List<SignRecord> listByOrderId(Long orderId);
    Map<String, Object> sign(Long deliveryId, String signPerson, String signRemark);
}