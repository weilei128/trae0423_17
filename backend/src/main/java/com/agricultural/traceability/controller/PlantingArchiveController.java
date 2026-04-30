package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.PlantingArchive;
import com.agricultural.traceability.service.PlantingArchiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planting-archive")
@CrossOrigin
public class PlantingArchiveController {

    @Autowired
    private PlantingArchiveService plantingArchiveService;

    @GetMapping("/list")
    public Result<List<PlantingArchive>> list() {
        List<PlantingArchive> list = plantingArchiveService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<PlantingArchive> getById(@PathVariable Long id) {
        PlantingArchive archive = plantingArchiveService.getById(id);
        return Result.success(archive);
    }

    @GetMapping("/detail/{id}")
    public Result<PlantingArchive> getDetailById(@PathVariable Long id) {
        PlantingArchive archive = plantingArchiveService.getDetailById(id);
        return Result.success(archive);
    }

    @GetMapping("/farmer/{farmerId}")
    public Result<List<PlantingArchive>> listByFarmerId(@PathVariable Long farmerId) {
        List<PlantingArchive> list = plantingArchiveService.listByFarmerId(farmerId);
        return Result.success(list);
    }

    @GetMapping("/plot/{plotId}")
    public Result<List<PlantingArchive>> listByPlotId(@PathVariable Long plotId) {
        List<PlantingArchive> list = plantingArchiveService.listByPlotId(plotId);
        return Result.success(list);
    }

    @GetMapping("/status/{status}")
    public Result<List<PlantingArchive>> listByStatus(@PathVariable Integer status) {
        List<PlantingArchive> list = plantingArchiveService.listByStatus(status);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody PlantingArchive archive) {
        boolean result = plantingArchiveService.saveArchive(archive);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody PlantingArchive archive) {
        boolean result = plantingArchiveService.updateArchive(archive);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = plantingArchiveService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}