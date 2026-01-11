package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.dto.PostCreateRequest;
import com.mes.common.dto.PostQueryRequest;
import com.mes.common.dto.PostUpdateRequest;
import com.mes.common.entity.SysPost;
import com.mes.system.mapper.SysPostMapper;
import com.mes.system.service.SysPostService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SysPostServiceImpl extends ServiceImpl<SysPostMapper, SysPost> implements SysPostService {
    
    @Override
    public IPage<SysPost> getPostList(PostQueryRequest request) {
        Page<SysPost> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysPost> wrapper = new LambdaQueryWrapper<>();
        
        if (request.getPostName() != null && !request.getPostName().isEmpty()) {
            wrapper.like(SysPost::getPostName, request.getPostName());
        }
        if (request.getPostCode() != null && !request.getPostCode().isEmpty()) {
            wrapper.like(SysPost::getPostCode, request.getPostCode());
        }
        if (request.getStatus() != null) {
            wrapper.eq(SysPost::getStatus, request.getStatus());
        }
        
        wrapper.orderByAsc(SysPost::getSort);
        wrapper.orderByDesc(SysPost::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public SysPost getPostById(Long id) {
        return getById(id);
    }
    
    @Override
    public SysPost getPostByCode(String postCode) {
        LambdaQueryWrapper<SysPost> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysPost::getPostCode, postCode);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public SysPost createPost(PostCreateRequest request) {
        SysPost existingPost = getPostByCode(request.getPostCode());
        if (existingPost != null) {
            throw new RuntimeException("岗位编码已存在");
        }
        
        SysPost post = new SysPost();
        BeanUtils.copyProperties(request, post);
        
        if (post.getSort() == null) {
            post.setSort(0);
        }
        if (post.getStatus() == null) {
            post.setStatus(1);
        }
        
        save(post);
        return post;
    }
    
    @Override
    @Transactional
    public SysPost updatePost(PostUpdateRequest request) {
        SysPost post = getById(request.getId());
        if (post == null) {
            throw new RuntimeException("岗位不存在");
        }
        
        if (request.getPostCode() != null && !request.getPostCode().equals(post.getPostCode())) {
            SysPost existingPost = getPostByCode(request.getPostCode());
            if (existingPost != null) {
                throw new RuntimeException("岗位编码已存在");
            }
            post.setPostCode(request.getPostCode());
        }
        
        if (request.getPostName() != null) {
            post.setPostName(request.getPostName());
        }
        if (request.getDescription() != null) {
            post.setDescription(request.getDescription());
        }
        if (request.getSort() != null) {
            post.setSort(request.getSort());
        }
        if (request.getStatus() != null) {
            post.setStatus(request.getStatus());
        }
        
        updateById(post);
        return post;
    }
    
    @Override
    @Transactional
    public boolean deletePost(Long id) {
        SysPost post = getById(id);
        if (post == null) {
            throw new RuntimeException("岗位不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updatePostStatus(Long id, Integer status) {
        SysPost post = getById(id);
        if (post == null) {
            throw new RuntimeException("岗位不存在");
        }
        post.setStatus(status);
        return updateById(post);
    }
}
