package com.agricultural.traceability.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.agricultural.traceability.entity.Farmer;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FarmerMapper extends BaseMapper<Farmer> {
}