package com.hdc.entity.dto.request.estate;

import com.hdc.entity.po.estate.EstateTypeImgPo;
import com.hdc.entity.po.house.HouseTypeImgPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*添加户型图
**/
@Data
public class AddSingleHouseTypeImgRequest {
    /**
     * 户型图片信息
     **/
    @ApiModelProperty(value = "户型图片", required = true)
    public HouseTypeImgPo houseTypeImg;
}
