package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.DeptCreateRequest;
import com.mes.common.dto.DeptQueryRequest;
import com.mes.common.dto.DeptUpdateRequest;
import com.mes.common.entity.SysDept;
import com.mes.common.result.Result;
import com.mes.system.service.SysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/dept")
@CrossOrigin(origins = "*")
public class SysDeptController {
    
    @Autowired
    private SysDeptService sysDeptService;
    
    @GetMapping("/list")
    public Result<IPage<SysDept>> getDeptList(DeptQueryRequest request) {
        IPage<SysDept> page = sysDeptService.getDeptList(request);
        return Result.success(page);
    }
    
    @GetMapping("/tree")
    public Result<List<SysDept>> getDeptTree() {
        List<SysDept> tree = sysDeptService.getDeptTree();
        return Result.success(tree);
    }
    
    @GetMapping("/{id}")
    public Result<SysDept> getDeptById(@PathVariable Long id) {
        SysDept dept = sysDeptService.getDeptById(id);
        return Result.success(dept);
    }
    
    @PostMapping
    public Result<SysDept> createDept(@RequestBody DeptCreateRequest request) {
        SysDept dept = sysDeptService.createDept(request);
        return Result.success(dept);
    }
    
    @PutMapping
    public Result<SysDept> updateDept(@RequestBody DeptUpdateRequest request) {
        SysDept dept = sysDeptService.updateDept(request);
        return Result.success(dept);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteDept(@PathVariable Long id) {
        sysDeptService.deleteDept(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updateDeptStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysDeptService.updateDeptStatus(id, status);
        return Result.success();
    }
}
