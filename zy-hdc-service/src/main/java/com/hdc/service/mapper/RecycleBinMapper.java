package com.hdc.service.mapper;



import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.criteria.RecycleBinCriteria;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.entity.po.estate.EstateStorePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecycleBinMapper {

    List<RecycleBinPo> searchByCriteria(RecycleBinCriteria request);

    Integer batchDeleteHouse(@Param("ids")List<Long> houseIdList);

    Integer batchRestoreHouse(@Param("ids")List<Long> houseIdList);
}
