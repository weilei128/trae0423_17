package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.Variety;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface VarietyService extends IService<Variety> {
    List<Variety> listAll();
    Variety getById(Long id);
    boolean saveVariety(Variety variety);
    boolean updateVariety(Variety variety);
    boolean deleteById(Long id);
    List<Variety> listByCategory(String category);
}