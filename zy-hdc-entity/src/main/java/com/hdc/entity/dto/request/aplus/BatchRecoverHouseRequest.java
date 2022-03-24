package com.hdc.entity.dto.request.aplus;

import lombok.Data;

import java.util.List;

/**
 * 批量恢复房源接口
 * */
@Data
public class BatchRecoverHouseRequest {
    public List<String> aplusIds;
    public String employeeNo;
}