package com.hdc.entity.dto.request.Gscope;

import lombok.Data;

/**
*根据板块ID删除板块
**/
@Data
public class DeleteGscopeByIdRequest {
    /**
     * 板块ID
     **/
    public Integer gscopeId;
}
