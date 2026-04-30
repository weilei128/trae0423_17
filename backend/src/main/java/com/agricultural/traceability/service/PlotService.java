package com.agricultural.traceability.service;

import com.agricultural.traceability.entity.Plot;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface PlotService extends IService<Plot> {
    List<Plot> listAll();
    Plot getById(Long id);
    boolean savePlot(Plot plot);
    boolean updatePlot(Plot plot);
    boolean deleteById(Long id);
    List<Plot> listByStatus(Integer status);
}