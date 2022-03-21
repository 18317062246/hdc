package com.hdc.service.mapper;



import com.hdc.entity.po.baseInfo.GscopePo;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.criteria.GscopeCriteria;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GscopeMapper {
    Integer insert(GscopePo t);
    Integer updateById(GscopePo t);
    Integer deleteGscope(@Param("id") Integer storeId,@Param("userNo")String userNo,@Param("userName")String userName);
    GscopePo getById(@Param("id") Integer integer);
    List<GscopePo> searchGscope(GscopeCriteria request);
    List<String> checkDelete(@Param("id") Integer gscopeID);
    Integer getByDistrictAndGscope(@Param("districtId") Integer districtId, @Param("gscopeId") Integer gscopeId, @Param("gscopeName") String gscopeName);
}
