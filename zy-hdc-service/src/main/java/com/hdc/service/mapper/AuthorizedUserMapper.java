package com.hdc.service.mapper;

import com.hdc.entity.po.AuthorizedUserPo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorizedUserMapper {
    AuthorizedUserPo getById(@Param("userNo") String userNo);
    int updateUserInfoById(AuthorizedUserPo po);
}
