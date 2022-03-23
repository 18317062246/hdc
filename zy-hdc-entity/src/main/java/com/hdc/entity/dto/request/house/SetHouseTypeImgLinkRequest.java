package com.hdc.entity.dto.request.house;

import com.hdc.entity.po.house.SetHouseTypeImgLinkPo;
import lombok.Data;

import java.util.List;

/**
*设置户型图关联
**/
@Data
public class SetHouseTypeImgLinkRequest {
    /**
     * 设置户型图集合
     **/
    public List<SetHouseTypeImgLinkPo> houseTypeImgs;
}