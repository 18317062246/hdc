package com.hdc.entity.dto.request.school;

import lombok.Data;

/**
 *学校管理导入数据对应小区
 **/
@Data
public class AddEstateSchoolRequest {
    /**
     *学校id
     **/
    public Integer schoolID;
    /**
     *对应小区ids
     **/
    public int[] estateIds;
}
