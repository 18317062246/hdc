package com.hdc.entity.dto.request.file;

import lombok.Data;

/**
*导入excel 请求
**/
@Data
public class ImportEstateReguest {
    /**
     * 文件路径
     **/
    public String fileUrl;
}
