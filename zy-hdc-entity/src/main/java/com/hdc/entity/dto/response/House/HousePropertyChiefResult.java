package com.hdc.entity.dto.response.House;

import com.hdc.entity.po.House.HousePropertyChief;
import lombok.Data;

import java.util.List;


/**
*房源联系人 返回结果
**/
@Data
public class HousePropertyChiefResult {
    public List<HousePropertyChief> result;

    public Boolean flag;

    public String errorMsg;

    public String runTime;
}