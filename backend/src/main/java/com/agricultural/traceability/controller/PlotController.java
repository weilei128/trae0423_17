package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.Plot;
import com.agricultural.traceability.service.PlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plot")
@CrossOrigin
public class PlotController {

    @Autowired
    private PlotService plotService;

    @GetMapping("/list")
    public Result<List<Plot>> list() {
        List<Plot> list = plotService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Plot> getById(@PathVariable Long id) {
        Plot plot = plotService.getById(id);
        return Result.success(plot);
    }

    @GetMapping("/status/{status}")
    public Result<List<Plot>> listByStatus(@PathVariable Integer status) {
        List<Plot> list = plotService.listByStatus(status);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Plot plot) {
        boolean result = plotService.savePlot(plot);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Plot plot) {
        boolean result = plotService.updatePlot(plot);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = plotService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}