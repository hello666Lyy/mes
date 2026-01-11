package com.mes.material.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.MaterialOutbound;

import java.time.LocalDate;

public interface MaterialOutboundService {
    
    IPage<MaterialOutbound> getOutboundList(String materialCode, String materialName, String outboundNo, Integer status, Integer pageNum, Integer pageSize);
    
    MaterialOutbound getOutboundById(Long id);
    
    MaterialOutbound getOutboundByNo(String outboundNo);
    
    boolean createOutbound(MaterialOutbound outbound);
    
    boolean updateOutbound(MaterialOutbound outbound);
    
    boolean deleteOutbound(Long id);
    
    boolean cancelOutbound(Long id);
    
    long countByDate(LocalDate date);
}
