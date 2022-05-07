package com.hdc.entity.dto.request.community;

import lombok.Data;

import java.util.List;

@Data
public class DeleteCommunityRequest {
    private List<Integer> estateIds;

}
