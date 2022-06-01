package com.hdc.entity.dto.request.estate;

import lombok.Data;

/**
 * 删除楼盘文书
 **/
@Data
public class DeleteEstateFileRequest {
    /**
     * 楼盘文书id
     **/
    public Long estateFileID;
}
