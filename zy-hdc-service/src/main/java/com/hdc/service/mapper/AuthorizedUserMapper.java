package com.hdc.service.mapper;

import com.hdc.entity.po.AuthorizedUser.AuthorizedUserPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorizedUserMapper {
    /**
     * 获取用户信息
     * */
    AuthorizedUserPo getById(@Param("userNo") String userNo);
    /**
    * 修改用户信息
    * */
    int updateUserInfoById(AuthorizedUserPo po);
}
