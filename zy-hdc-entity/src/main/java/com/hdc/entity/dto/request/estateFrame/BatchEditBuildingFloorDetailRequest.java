package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.util.List;

@Data
public class BatchEditBuildingFloorDetailRequest {
    private List<Integer> floorIDs;
}
