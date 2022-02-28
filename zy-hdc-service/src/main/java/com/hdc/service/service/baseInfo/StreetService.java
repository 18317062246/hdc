package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.request.street.*;
import com.hdc.entity.po.baseInfo.StreetPo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 街道服务
 * */
@Service
public class StreetService {

    /**
     * 根据id查找街道信息
     */
    public StreetPo getStreetById(GetStreetByIdRequest request) {
        return null;
    }

    /**
     * 添加街道信息
     */
    public Integer addStreet(AddStreetRequest request) {
        return 0;
    }

    /**
     * 更新街道信息
     */
    public Integer updateStreet(UpdateStreetRequest request) {
        return 0;
    }

    /**
     * 根据街道id列表批量删除街道
     */
    public Integer deleteStreetById(DeleteStreetByIdRequest request) {
        return 0;
    }

    /**
     * 搜索街道
     */
    public List<StreetPo> searchStreet(SearchStreetRequest request) {
        return null;
    }
}
