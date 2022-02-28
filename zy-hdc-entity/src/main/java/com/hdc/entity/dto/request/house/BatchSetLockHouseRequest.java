package com.hdc.entity.dto.request.house;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*根据房间id集合批量锁定房间
**/
@Data
public class BatchSetLockHouseRequest {
    /**
     * 是否锁定
     **/
    public Boolean IsLock;
    /**
     * 房间ID集合
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> HouseIds;
}
