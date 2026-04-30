package com.agricultural.traceability.controller;

import com.agricultural.traceability.common.Result;
import com.agricultural.traceability.entity.Farmer;
import com.agricultural.traceability.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmer")
@CrossOrigin
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    @GetMapping("/list")
    public Result<List<Farmer>> list() {
        List<Farmer> list = farmerService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<Farmer> getById(@PathVariable Long id) {
        Farmer farmer = farmerService.getById(id);
        return Result.success(farmer);
    }

    @PostMapping("/save")
    public Result<Boolean> save(@RequestBody Farmer farmer) {
        boolean result = farmerService.saveFarmer(farmer);
        return result ? Result.success(true) : Result.error("保存失败");
    }

    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody Farmer farmer) {
        boolean result = farmerService.updateFarmer(farmer);
        return result ? Result.success(true) : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean result = farmerService.deleteById(id);
        return result ? Result.success(true) : Result.error("删除失败");
    }
}