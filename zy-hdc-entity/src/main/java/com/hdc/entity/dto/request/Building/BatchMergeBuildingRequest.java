package com.hdc.entity.dto.request.Building;

import lombok.Data;

import java.util.List;

/**
*批量合并栋座请求
**/
@Data
public class BatchMergeBuildingRequest {
    /**
     * 源栋座Id集合
     **/
    public List<Long> originBuildingIds;

    /**
     * 目标栋座id集合
     **/
    public List<Long> targetBuildingIds;

    /**
     * 源楼盘Id
     **/
    public Integer originEstateId;

    /**
     * 目标楼盘id
     **/
    public Integer targetEstateId;

}