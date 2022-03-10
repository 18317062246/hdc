package com.hdc.entity.dto.request.school;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*批量删除学校，根据学校Id列表
**/
@Data
public class BatchDeleteSchoolRequest {
    /**
     * 学校Id列表
     **/
    @ApiModelProperty(value = "学校Id列表", required = true)
    public List<Integer> schoolIdList;
}