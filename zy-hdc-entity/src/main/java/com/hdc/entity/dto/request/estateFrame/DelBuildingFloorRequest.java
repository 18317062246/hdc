package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.util.List;

@Data
public class DelBuildingFloorRequest {
    private List<Integer> floorIDs;
}
