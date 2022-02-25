package com.hdc.entity.dto.request.School;

import com.hdc.entity.po.School.SchoolImage;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*添加或者更新学校图片信息
**/
@Data
public class AddOrUpdateSchoolImageRequest {
    /**
     * 学校图片信息
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<SchoolImage> schoolImages;
}