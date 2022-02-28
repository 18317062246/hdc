package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.po.baseInfo.GscopePo;
import org.springframework.stereotype.Service;

/**
 * 板块Service
 * */
@Service
public class GscopeService {
    /**
     * 增加板块
     */
    public Integer addGscope(AddGscopeRequest request) {
        return 0;
    }

    /**
     * 根据ID删除板块信息
     */
    public Integer deleteGscopeById(DeleteGscopeByIdRequest request) {
        return 0;
    }

    /**
     * 根据板块ID查找板块信息
     */
    public GscopePo getGscopeById(GetGscopeByIdRequest request) {
        return null;
    }

    /**
     * 搜索板块
     */
    public PageInfo<GscopePo> searchGscope(SearchGscopeRequest request) {
        return null;
    }


    /**
     * 根据城市ID和板块ID更新板块信息
     */
    public Integer updateGscope(UpdateGscopeRequest request) {
        return 0;
    }

    /**
     * 检查板块名字是否存在
     */
    public Boolean checkGscopeName(CheckGscopeNameRequest request) {
        return false;
    }
}
