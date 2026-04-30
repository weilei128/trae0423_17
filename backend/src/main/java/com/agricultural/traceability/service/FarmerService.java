package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.Farmer;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface FarmerService extends IService<Farmer> {
    List<Farmer> listAll();
    Farmer getById(Long id);
    boolean saveFarmer(Farmer farmer);
    boolean updateFarmer(Farmer farmer);
    boolean deleteById(Long id);
}