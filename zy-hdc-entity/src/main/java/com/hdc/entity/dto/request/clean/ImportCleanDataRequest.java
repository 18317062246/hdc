package com.hdc.entity.dto.request.clean;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
*导入清洗数据
**/
@Data
public class ImportCleanDataRequest {
    /**
     * excel文件url
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public String fileUrl;
}