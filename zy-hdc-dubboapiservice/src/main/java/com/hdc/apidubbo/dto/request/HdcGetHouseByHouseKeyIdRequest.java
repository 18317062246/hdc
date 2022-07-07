package com.hdc.apidubbo.dto.request;

/**
*根据housekeyid 获取房间信息
**/
import lombok.Data;

import java.io.Serializable;

@Data
public class HdcGetHouseByHouseKeyIdRequest implements Serializable {
    /**
     * houseKeyId
     **/
    public String housekeyid;

}