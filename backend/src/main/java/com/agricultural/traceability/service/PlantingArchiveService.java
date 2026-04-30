package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.PlantingArchive;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface PlantingArchiveService extends IService<PlantingArchive> {
    List<PlantingArchive> listAll();
    PlantingArchive getById(Long id);
    PlantingArchive getDetailById(Long id);
    boolean saveArchive(PlantingArchive archive);
    boolean updateArchive(PlantingArchive archive);
    boolean deleteById(Long id);
    List<PlantingArchive> listByFarmerId(Long farmerId);
    List<PlantingArchive> listByPlotId(Long plotId);
    List<PlantingArchive> listByStatus(Integer status);
}