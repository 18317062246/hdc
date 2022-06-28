package com.hdc.entity.dto.request.estate;

import com.hdc.entity.po.estate.EstateFilePo;
import lombok.Data;

import java.io.Serializable;

/**
 * 添加楼盘文书
 **/
@Data
public class AddEstateFileRequest implements Serializable {
    public EstateFilePo estateFilePo;
}
