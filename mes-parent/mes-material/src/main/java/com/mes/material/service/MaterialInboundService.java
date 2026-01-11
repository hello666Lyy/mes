package com.mes.material.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.MaterialInbound;

import java.time.LocalDate;

public interface MaterialInboundService {
    
    IPage<MaterialInbound> getInboundList(String materialCode, String materialName, String inboundNo, Integer status, Integer pageNum, Integer pageSize);
    
    MaterialInbound getInboundById(Long id);
    
    MaterialInbound getInboundByNo(String inboundNo);
    
    boolean createInbound(MaterialInbound inbound);
    
    boolean updateInbound(MaterialInbound inbound);
    
    boolean deleteInbound(Long id);
    
    boolean cancelInbound(Long id);
    
    long countByDate(LocalDate date);
}
