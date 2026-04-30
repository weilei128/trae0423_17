package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.PlantingArchive;
import com.agricultural.traceability.mapper.PlantingArchiveMapper;
import com.agricultural.traceability.service.PlantingArchiveService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlantingArchiveServiceImpl extends ServiceImpl<PlantingArchiveMapper, PlantingArchive> implements PlantingArchiveService {

    @Override
    public List<PlantingArchive> listAll() {
        return list();
    }

    @Override
    public PlantingArchive getById(Long id) {
        return super.getById(id);
    }

    @Override
    public PlantingArchive getDetailById(Long id) {
        return getById(id);
    }

    @Override
    public boolean saveArchive(PlantingArchive archive) {
        if (archive.getStatus() == null) {
            archive.setStatus(1);
        }
        if (archive.getArchiveNo() == null) {
            archive.setArchiveNo("PA" + System.currentTimeMillis());
        }
        return save(archive);
    }

    @Override
    public boolean updateArchive(PlantingArchive archive) {
        return updateById(archive);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<PlantingArchive> listByFarmerId(Long farmerId) {
        LambdaQueryWrapper<PlantingArchive> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PlantingArchive::getFarmerId, farmerId);
        return list(wrapper);
    }

    @Override
    public List<PlantingArchive> listByPlotId(Long plotId) {
        LambdaQueryWrapper<PlantingArchive> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PlantingArchive::getPlotId, plotId);
        return list(wrapper);
    }

    @Override
    public List<PlantingArchive> listByStatus(Integer status) {
        LambdaQueryWrapper<PlantingArchive> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PlantingArchive::getStatus, status);
        return list(wrapper);
    }
}