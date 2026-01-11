package com.mes.material.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.Material;

public interface MaterialService {
    
    IPage<Material> getMaterialList(String materialCode, String materialName, String materialType, Integer status, Integer pageNum, Integer pageSize);
    
    Material getMaterialById(Long id);
    
    Material getMaterialByCode(String materialCode);
    
    boolean createMaterial(Material material);
    
    boolean updateMaterial(Material material);
    
    boolean deleteMaterial(Long id);
    
    long count();
    
    long countLowStock();
}
