package com.hdc.entity.dto.request.gscope;

import lombok.Data;

/**
*根据城市ID和板块ID查找板块信息
**/
@Data
public class GetGscopeByIdRequest {
    /**
     * 板块iD
     **/
    public Integer gscopeId;
}