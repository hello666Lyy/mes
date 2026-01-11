package com.mes.quality.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mes.common.entity.QualityInspection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface QualityInspectionMapper extends BaseMapper<QualityInspection> {
    
    @Select("SELECT * FROM mes_quality_inspection WHERE inspection_date = #{date}")
    List<QualityInspection> findByInspectionDate(@Param("date") LocalDate date);
    
    @Select("SELECT * FROM mes_quality_inspection WHERE inspection_result = #{result}")
    List<QualityInspection> findByInspectionResult(@Param("result") String result);
    
    @Select("SELECT * FROM mes_quality_inspection WHERE related_order_no = #{orderNo}")
    List<QualityInspection> findByRelatedOrderNo(@Param("orderNo") String orderNo);
    
    @Select("SELECT * FROM mes_quality_inspection WHERE material_code = #{materialCode}")
    List<QualityInspection> findByMaterialCode(@Param("materialCode") String materialCode);
    
    @Select("SELECT COUNT(*) FROM mes_quality_inspection WHERE inspection_result = #{result}")
    long countByResult(@Param("result") String result);
    
    @Select("SELECT COUNT(*) FROM mes_quality_inspection WHERE status = #{status}")
    long countByStatus(@Param("status") String status);
}
