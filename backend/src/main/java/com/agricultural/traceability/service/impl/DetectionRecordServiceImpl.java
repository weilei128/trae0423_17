package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.DetectionRecord;
import com.agricultural.traceability.mapper.DetectionRecordMapper;
import com.agricultural.traceability.service.DetectionRecordService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetectionRecordServiceImpl extends ServiceImpl<DetectionRecordMapper, DetectionRecord> implements DetectionRecordService {

    @Override
    public List<DetectionRecord> listAll() {
        return list();
    }

    @Override
    public DetectionRecord getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveRecord(DetectionRecord record) {
        if (record.getDetectionNo() == null) {
            record.setDetectionNo("DET" + System.currentTimeMillis());
        }
        if (record.getResult() == null) {
            record.setResult(0);
        }
        return save(record);
    }

    @Override
    public boolean updateRecord(DetectionRecord record) {
        return updateById(record);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<DetectionRecord> listByArchiveId(Long archiveId) {
        LambdaQueryWrapper<DetectionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DetectionRecord::getArchiveId, archiveId);
        wrapper.orderByDesc(DetectionRecord::getDetectionDate);
        return list(wrapper);
    }

    @Override
    public List<DetectionRecord> listByBatchNo(String batchNo) {
        LambdaQueryWrapper<DetectionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DetectionRecord::getBatchNo, batchNo);
        return list(wrapper);
    }

    @Override
    public List<DetectionRecord> listByResult(Integer result) {
        LambdaQueryWrapper<DetectionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DetectionRecord::getResult, result);
        return list(wrapper);
    }
}