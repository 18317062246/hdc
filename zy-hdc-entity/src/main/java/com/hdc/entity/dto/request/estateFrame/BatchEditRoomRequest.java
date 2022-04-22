package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.util.List;

@Data
public class BatchEditRoomRequest {
    private List<String> roomCodes;

    private String buildingArea;

    private String actualArea;
}
