package com.hdc.entity.dto.request.estate;

import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.house.HouseTypeImgPo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
* 小区图
**/
@Data
public class AddSingleEstateImgRequest implements Serializable {
    /**
     * 小区图信息
     **/
    @ApiModelProperty(value = "小区图片", required = true)
    public EstateImgPo estateImg;
}
