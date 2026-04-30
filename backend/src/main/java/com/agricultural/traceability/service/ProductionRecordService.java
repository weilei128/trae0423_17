package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.ProductionRecord;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface ProductionRecordService extends IService<ProductionRecord> {
    List<ProductionRecord> listAll();
    ProductionRecord getById(Long id);
    boolean saveRecord(ProductionRecord record);
    boolean updateRecord(ProductionRecord record);
    boolean deleteById(Long id);
    List<ProductionRecord> listByArchiveId(Long archiveId);
    List<ProductionRecord> listByType(Integer type);
}