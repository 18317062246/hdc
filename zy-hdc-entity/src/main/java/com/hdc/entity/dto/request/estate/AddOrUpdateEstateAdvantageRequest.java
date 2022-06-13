package com.hdc.entity.dto.request.estate;

import lombok.Data;

/**
 * 添加修改楼盘优势
 **/
@Data
public class AddOrUpdateEstateAdvantageRequest {
    /**
     * 楼盘ID
     **/
    public Integer estateId;
    /**
     * 楼盘优势
     **/
    public String estateAdvantage;
}
