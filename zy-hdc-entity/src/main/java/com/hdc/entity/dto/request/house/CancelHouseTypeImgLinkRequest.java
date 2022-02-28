package com.hdc.entity.dto.request.house;

import lombok.Data;

import java.util.List;

/**
*取消户型图关联
**/
@Data
public class CancelHouseTypeImgLinkRequest {
    /**
     * 房间id 集合
     **/
    public List<Long> houseIds;
}