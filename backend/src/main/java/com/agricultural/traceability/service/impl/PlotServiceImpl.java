package com.agricultural.traceability.service.impl;

import com.agricultural.traceability.entity.Plot;
import com.agricultural.traceability.mapper.PlotMapper;
import com.agricultural.traceability.service.PlotService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlotServiceImpl extends ServiceImpl<PlotMapper, Plot> implements PlotService {

    @Override
    public List<Plot> listAll() {
        return list();
    }

    @Override
    public Plot getById(Long id) {
        return super.getById(id);
    }

    @Override
    public boolean savePlot(Plot plot) {
        if (plot.getStatus() == null) {
            plot.setStatus(1);
        }
        if (plot.getPlotNo() == null) {
            plot.setPlotNo("PLOT" + System.currentTimeMillis());
        }
        return save(plot);
    }

    @Override
    public boolean updatePlot(Plot plot) {
        return updateById(plot);
    }

    @Override
    public boolean deleteById(Long id) {
        return removeById(id);
    }

    @Override
    public List<Plot> listByStatus(Integer status) {
        LambdaQueryWrapper<Plot> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Plot::getStatus, status);
        return list(wrapper);
    }
}