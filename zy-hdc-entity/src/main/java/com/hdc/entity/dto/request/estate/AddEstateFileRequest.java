package com.hdc.entity.dto.request.estate;

import com.hdc.entity.po.estate.EstateFilePo;
import lombok.Data;

/**
 * 添加楼盘文书
 **/
@Data
public class AddEstateFileRequest {
    public EstateFilePo estateFilePo;
}
