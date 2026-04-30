package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.ProductionRecord;
import com.agricultural.traceability.mapper.ProductionRecordMapper;
import com.agricultural.traceability.service.ProductionRecordService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductionRecordServiceImpl extends ServiceImpl<ProductionRecordMapper, ProductionRecord> implements ProductionRecordService {

    @Override
    public List<ProductionRecord> listAll() {
        return list();
    }

    @Override
    public ProductionRecord getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveRecord(ProductionRecord record) {
        if (record.getRecordNo() == null) {
            record.setRecordNo("PR" + System.currentTimeMillis());
        }
        return save(record);
    }

    @Override
    public boolean updateRecord(ProductionRecord record) {
        return updateById(record);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<ProductionRecord> listByArchiveId(Long archiveId) {
        LambdaQueryWrapper<ProductionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductionRecord::getArchiveId, archiveId);
        wrapper.orderByDesc(ProductionRecord::getOperationDate);
        return list(wrapper);
    }

    @Override
    public List<ProductionRecord> listByType(Integer type) {
        LambdaQueryWrapper<ProductionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductionRecord::getType, type);
        return list(wrapper);
    }
}