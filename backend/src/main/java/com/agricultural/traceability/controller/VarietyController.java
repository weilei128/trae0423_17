package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.Variety;
import com.agricultural.traceability.service.VarietyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/variety")
@CrossOrigin
public class VarietyController {

    @Autowired
    private VarietyService varietyService;

    @GetMapping("/list")
    public Result<List<Variety>> list() {
        List<Variety> list = varietyService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Variety> getById(@PathVariable Long id) {
        Variety variety = varietyService.getById(id);
        return Result.success(variety);
    }

    @GetMapping("/category/{category}")
    public Result<List<Variety>> listByCategory(@PathVariable String category) {
        List<Variety> list = varietyService.listByCategory(category);
        return Result.success(list);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Variety variety) {
        boolean result = varietyService.saveVariety(variety);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Variety variety) {
        boolean result = varietyService.updateVariety(variety);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = varietyService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}