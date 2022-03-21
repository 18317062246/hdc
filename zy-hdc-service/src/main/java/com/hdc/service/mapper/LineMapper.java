package com.hdc.service.mapper;


import com.hdc.entity.dto.request.line.CheckLineNameRequest;
import com.hdc.entity.dto.request.line.SearchLineRequest;
import com.hdc.entity.po.baseInfo.LinePo;
import com.hdc.entity.po.criteria.LineCriteria;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LineMapper {
    /**
     * 根据地铁线ID查找地铁线
     **/
    LinePo getById(@Param("lineID") Integer lineId);
    /**
    * 检查地铁线名字是否存在
    * */
    Integer checkLineName(@Param("lineName") String lineName,@Param("lineId") Integer lineId,@Param("cityId") Integer cytyId);

    Integer insert(LinePo t);

    Integer getByCityAndLine(LinePo linePo);

    Integer updateById(LinePo t);

    Integer batchDeleteLine(@Param("list")List<Integer> list);

    List<Integer> filterIds(@Param("list")List<Integer> list);

    List<LinePo> searchByCriteria(LineCriteria request);

    List<String> checkDelete(@Param("list")List<Integer> list);
}
