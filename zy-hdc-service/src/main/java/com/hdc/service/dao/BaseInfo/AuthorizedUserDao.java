package com.hdc.service.dao.BaseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.BaseInfo.AuthorizedUserPo;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.AuthorizedUserMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@DS("hdc")
public class AuthorizedUserDao implements IBaseDao<AuthorizedUserPo, String> {

    @Resource
    private AuthorizedUserMapper authorizedUserMapper;

    @Override
    public AuthorizedUserPo insert(AuthorizedUserPo t) {
        return null;
    }

    @Override
    public Integer markForDelete(String id) {
        return 0;
    }

    @Override
    public Integer updateById(AuthorizedUserPo t) {
        return authorizedUserMapper.updateUserInfoById(t);
    }

    @Override
    public AuthorizedUserPo getById(String userNo) {
        return authorizedUserMapper.getById(userNo);
    }
}
