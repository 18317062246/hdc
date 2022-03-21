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
    @ApiModelProperty(value = "excel文件url", required = true)
    public String fileUrl;
}