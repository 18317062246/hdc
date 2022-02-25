package com.hdc.entity.dto.request.RecycleBin;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
*批量恢复房源
**/
@Data
public class BatchRestoreHouseRequest {

    /**
     * 房源id列表
     **/
    @ApiModelProperty(value = "栋座请求信息", required = true)
    public List<Long> houseIdList;
}
