package com.hdc.entity.dto.request.EnumItem;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 检查枚举项名字是否存在
 * */
@Data
public class CheckEnumItemNameRequest {
    /**
     * 枚举项名
     */
    @ApiModelProperty(value = "枚举项名", required = true)
    public String enumItemName;

    /**
     * 枚举项id
     */
    public Integer enumItemId;

    /**
     * 枚举id
     */
    public Integer enumId;
}