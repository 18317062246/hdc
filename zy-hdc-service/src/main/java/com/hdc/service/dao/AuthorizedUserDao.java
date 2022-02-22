package com.hdc.service.dao;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.entity.po.AuthorizedUserPo;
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
    public AuthorizedUserPo Insert(AuthorizedUserPo t) {
        return null;
    }

    @Override
    public int MarkForDelete(AuthorizedUserPo id) {
        return 0;
    }

    @Override
    public int UpdateById(String id, AuthorizedUserPo t) {
        return 0;
    }

    @Override
    public AuthorizedUserPo GetById(AuthorizedUserPo id) {
        return authorizedUserMapper.GetById(id.getUserNo());
    }
}
