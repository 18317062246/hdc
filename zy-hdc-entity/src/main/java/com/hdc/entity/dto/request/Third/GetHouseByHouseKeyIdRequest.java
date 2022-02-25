package com.hdc.entity.dto.request.Third;

/**
*根据housekeyid 获取房间信息
**/
import lombok.Data;

import java.util.UUID;

@Data
public class GetHouseByHouseKeyIdRequest {
    /**
     * houseKeyId
     **/
    public UUID housekeyid;
}
