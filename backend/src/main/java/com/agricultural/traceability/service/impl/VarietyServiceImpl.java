package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.Variety;
import com.agricultural.traceability.mapper.VarietyMapper;
import com.agricultural.traceability.service.VarietyService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VarietyServiceImpl extends ServiceImpl<VarietyMapper, Variety> implements VarietyService {

    @Override
    public List<Variety> listAll() {
        return list();
    }

    @Override
    public Variety getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveVariety(Variety variety) {
        if (variety.getStatus() == null) {
            variety.setStatus(1);
        }
        if (variety.getVarietyNo() == null) {
            variety.setVarietyNo("VAR" + System.currentTimeMillis());
        }
        return save(variety);
    }

    @Override
    public boolean updateVariety(Variety variety) {
        return updateById(variety);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<Variety> listByCategory(String category) {
        LambdaQueryWrapper<Variety> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Variety::getCategory, category);
        return list(wrapper);
    }
}