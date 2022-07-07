package com.hdc.apidubbo.dto.request;


import lombok.Data;

import java.io.Serializable;
import java.util.List;
/**
*A+根据房源keyid删除房间
**/
@Data
public class HdcDeleteHouseRequest implements Serializable {
    /**
     * 对应A+房间keyids
     **/
    public List<String> houseKeyIds;
    /**
     * A+ token
     **/
    public String aToken;
}
