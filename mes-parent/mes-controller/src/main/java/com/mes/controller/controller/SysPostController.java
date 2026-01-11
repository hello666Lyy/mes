package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.PostCreateRequest;
import com.mes.common.dto.PostQueryRequest;
import com.mes.common.dto.PostUpdateRequest;
import com.mes.common.entity.SysPost;
import com.mes.common.result.Result;
import com.mes.system.service.SysPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system/post")
@CrossOrigin(origins = "*")
public class SysPostController {
    
    @Autowired
    private SysPostService sysPostService;
    
    @GetMapping("/list")
    public Result<IPage<SysPost>> getPostList(PostQueryRequest request) {
        IPage<SysPost> page = sysPostService.getPostList(request);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<SysPost> getPostById(@PathVariable Long id) {
        SysPost post = sysPostService.getPostById(id);
        return Result.success(post);
    }
    
    @PostMapping
    public Result<SysPost> createPost(@RequestBody PostCreateRequest request) {
        SysPost post = sysPostService.createPost(request);
        return Result.success(post);
    }
    
    @PutMapping
    public Result<SysPost> updatePost(@RequestBody PostUpdateRequest request) {
        SysPost post = sysPostService.updatePost(request);
        return Result.success(post);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deletePost(@PathVariable Long id) {
        sysPostService.deletePost(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updatePostStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysPostService.updatePostStatus(id, status);
        return Result.success();
    }
}
