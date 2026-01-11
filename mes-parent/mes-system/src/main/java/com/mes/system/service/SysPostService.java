package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.PostCreateRequest;
import com.mes.common.dto.PostQueryRequest;
import com.mes.common.dto.PostUpdateRequest;
import com.mes.common.entity.SysPost;

public interface SysPostService {
    
    IPage<SysPost> getPostList(PostQueryRequest request);
    
    SysPost getPostById(Long id);
    
    SysPost getPostByCode(String postCode);
    
    SysPost createPost(PostCreateRequest request);
    
    SysPost updatePost(PostUpdateRequest request);
    
    boolean deletePost(Long id);
    
    boolean updatePostStatus(Long id, Integer status);
}
