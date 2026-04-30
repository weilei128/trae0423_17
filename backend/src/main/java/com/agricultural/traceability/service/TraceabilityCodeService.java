package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.TraceabilityCode;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface TraceabilityCodeService extends IService<TraceabilityCode> {
    List<TraceabilityCode> listAll();
    TraceabilityCode getById(Long id);
    TraceabilityCode getByCode(String code);
    boolean saveCode(TraceabilityCode code);
    boolean updateCode(TraceabilityCode code);
    boolean deleteById(Long id);
    List<TraceabilityCode> listByBatchNo(String batchNo);
    List<TraceabilityCode> listByArchiveId(Long archiveId);
    Map<String, Object> generateTraceabilityCode(Long archiveId, Long detectionId, String productName, Integer quantity, String unit);
    Map<String, Object> getTraceabilityInfo(String code);
}