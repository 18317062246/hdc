package com.hdc.entity.dto.request.third;

/**
*根据housekeyid 获取房间信息
**/
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;


public class GetHouseByHouseKeyIdRequest implements Serializable {
    /**
     * houseKeyId
     **/
    public String housekeyid;

    @JsonProperty("housekeyid")
    public String getHousekeyid() {
        return housekeyid;
    }

    public void setHousekeyid(String housekeyid) {
        this.housekeyid = housekeyid;
    }
}