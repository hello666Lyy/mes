package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.dto.DeptCreateRequest;
import com.mes.common.dto.DeptQueryRequest;
import com.mes.common.dto.DeptUpdateRequest;
import com.mes.common.entity.SysDept;
import com.mes.system.mapper.SysDeptMapper;
import com.mes.system.service.SysDeptService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SysDeptServiceImpl extends ServiceImpl<SysDeptMapper, SysDept> implements SysDeptService {
    
    @Override
    public IPage<SysDept> getDeptList(DeptQueryRequest request) {
        Page<SysDept> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        
        if (request.getDeptName() != null && !request.getDeptName().isEmpty()) {
            wrapper.like(SysDept::getDeptName, request.getDeptName());
        }
        if (request.getDeptCode() != null && !request.getDeptCode().isEmpty()) {
            wrapper.like(SysDept::getDeptCode, request.getDeptCode());
        }
        if (request.getStatus() != null) {
            wrapper.eq(SysDept::getStatus, request.getStatus());
        }
        if (request.getParentId() != null) {
            wrapper.eq(SysDept::getParentId, request.getParentId());
        }
        
        wrapper.orderByAsc(SysDept::getSort);
        wrapper.orderByDesc(SysDept::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public List<SysDept> getDeptTree() {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getStatus, 1);
        wrapper.orderByAsc(SysDept::getSort);
        
        List<SysDept> allDepts = list(wrapper);
        return buildDeptTree(allDepts, 0L);
    }
    
    private List<SysDept> buildDeptTree(List<SysDept> allDepts, Long parentId) {
        List<SysDept> tree = new ArrayList<>();
        for (SysDept dept : allDepts) {
            if (dept.getParentId().equals(parentId)) {
                List<SysDept> children = buildDeptTree(allDepts, dept.getId());
                dept.setChildren(children);
                tree.add(dept);
            }
        }
        return tree;
    }
    
    @Override
    public SysDept getDeptById(Long id) {
        return getById(id);
    }
    
    @Override
    public SysDept getDeptByCode(String deptCode) {
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getDeptCode, deptCode);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public SysDept createDept(DeptCreateRequest request) {
        SysDept existingDept = getDeptByCode(request.getDeptCode());
        if (existingDept != null) {
            throw new RuntimeException("部门编码已存在");
        }
        
        SysDept dept = new SysDept();
        BeanUtils.copyProperties(request, dept);
        
        if (dept.getSort() == null) {
            dept.setSort(0);
        }
        if (dept.getStatus() == null) {
            dept.setStatus(1);
        }
        
        save(dept);
        return dept;
    }
    
    @Override
    @Transactional
    public SysDept updateDept(DeptUpdateRequest request) {
        SysDept dept = getById(request.getId());
        if (dept == null) {
            throw new RuntimeException("部门不存在");
        }
        
        if (request.getDeptCode() != null && !request.getDeptCode().equals(dept.getDeptCode())) {
            SysDept existingDept = getDeptByCode(request.getDeptCode());
            if (existingDept != null) {
                throw new RuntimeException("部门编码已存在");
            }
            dept.setDeptCode(request.getDeptCode());
        }
        
        if (request.getParentId() != null) {
            if (request.getParentId().equals(request.getId())) {
                throw new RuntimeException("父部门不能是自己");
            }
            dept.setParentId(request.getParentId());
        }
        if (request.getDeptName() != null) {
            dept.setDeptName(request.getDeptName());
        }
        if (request.getLeader() != null) {
            dept.setLeader(request.getLeader());
        }
        if (request.getPhone() != null) {
            dept.setPhone(request.getPhone());
        }
        if (request.getEmail() != null) {
            dept.setEmail(request.getEmail());
        }
        if (request.getSort() != null) {
            dept.setSort(request.getSort());
        }
        if (request.getStatus() != null) {
            dept.setStatus(request.getStatus());
        }
        
        updateById(dept);
        return dept;
    }
    
    @Override
    @Transactional
    public boolean deleteDept(Long id) {
        SysDept dept = getById(id);
        if (dept == null) {
            throw new RuntimeException("部门不存在");
        }
        
        LambdaQueryWrapper<SysDept> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDept::getParentId, id);
        long childCount = count(wrapper);
        if (childCount > 0) {
            throw new RuntimeException("该部门下存在子部门，无法删除");
        }
        
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateDeptStatus(Long id, Integer status) {
        SysDept dept = getById(id);
        if (dept == null) {
            throw new RuntimeException("部门不存在");
        }
        dept.setStatus(status);
        return updateById(dept);
    }
}
