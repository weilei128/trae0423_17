package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.DetectionRecord;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface DetectionRecordService extends IService<DetectionRecord> {
    List<DetectionRecord> listAll();
    DetectionRecord getById(Long id);
    boolean saveRecord(DetectionRecord record);
    boolean updateRecord(DetectionRecord record);
    boolean deleteById(Long id);
    List<DetectionRecord> listByArchiveId(Long archiveId);
    List<DetectionRecord> listByBatchNo(String batchNo);
    List<DetectionRecord> listByResult(Integer result);
}