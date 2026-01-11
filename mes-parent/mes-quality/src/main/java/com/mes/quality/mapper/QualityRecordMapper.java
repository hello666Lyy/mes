package com.mes.quality.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mes.common.entity.QualityRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface QualityRecordMapper extends BaseMapper<QualityRecord> {
    
    @Select("SELECT * FROM mes_quality_record WHERE record_date = #{date}")
    List<QualityRecord> findByRecordDate(@Param("date") LocalDate date);
    
    @Select("SELECT * FROM mes_quality_record WHERE inspection_no = #{inspectionNo}")
    List<QualityRecord> findByInspectionNo(@Param("inspectionNo") String inspectionNo);
    
    @Select("SELECT * FROM mes_quality_record WHERE related_order_no = #{orderNo}")
    List<QualityRecord> findByRelatedOrderNo(@Param("orderNo") String orderNo);
    
    @Select("SELECT * FROM mes_quality_record WHERE material_code = #{materialCode}")
    List<QualityRecord> findByMaterialCode(@Param("materialCode") String materialCode);
    
    @Select("SELECT * FROM mes_quality_record WHERE qualified_status = #{status}")
    List<QualityRecord> findByQualifiedStatus(@Param("status") String status);
    
    @Select("SELECT COUNT(*) FROM mes_quality_record WHERE qualified_status = #{status}")
    long countByQualifiedStatus(@Param("status") String status);
    
    @Select("SELECT COUNT(*) FROM mes_quality_record WHERE inspection_result = #{result}")
    long countByInspectionResult(@Param("result") String result);
}
