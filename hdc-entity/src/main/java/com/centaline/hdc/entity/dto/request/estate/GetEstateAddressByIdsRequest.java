package com.centaline.hdc.entity.dto.request.estate;

import lombok.Data;

import java.util.List;

/**
 * 获取楼盘地址列表
 **/
@Data
public class GetEstateAddressByIdsRequest {

    /**
     * 楼盘ID集合
     **/
    public List<Integer> estateIds;
}
