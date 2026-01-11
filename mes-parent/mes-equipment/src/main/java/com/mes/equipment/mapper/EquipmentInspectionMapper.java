package com.mes.equipment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mes.common.entity.EquipmentInspection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface EquipmentInspectionMapper extends BaseMapper<EquipmentInspection> {
    
    @Select("SELECT COUNT(*) FROM mes_equipment_inspection WHERE inspection_result = #{result}")
    long countByResult(@Param("result") String result);
}
