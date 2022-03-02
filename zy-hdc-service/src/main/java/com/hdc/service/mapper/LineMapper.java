package com.hdc.service.mapper;

import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.entity.po.baseInfo.LinePo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LineMapper {
    /**
     * 根据地铁线ID查找地铁线
     **/
    LinePo getById(@Param("lineID") Integer lineId);
    /**
    * 修改用户信息
    * */
    Integer updateUserInfoById(AuthorizedUserPo po);
}
