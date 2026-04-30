package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.Farmer;
import com.agricultural.traceability.mapper.FarmerMapper;
import com.agricultural.traceability.service.FarmerService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FarmerServiceImpl extends ServiceImpl<FarmerMapper, Farmer> implements FarmerService {

    @Override
    public List<Farmer> listAll() {
        return list();
    }

    @Override
    public Farmer getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean saveFarmer(Farmer farmer) {
        if (farmer.getStatus() == null) {
            farmer.setStatus(1);
        }
        return save(farmer);
    }

    @Override
    public boolean updateFarmer(Farmer farmer) {
        return updateById(farmer);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }
}