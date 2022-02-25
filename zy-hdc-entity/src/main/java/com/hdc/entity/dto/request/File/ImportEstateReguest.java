package com.hdc.entity.dto.request.File;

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
