package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BatchEditRoomRequest {
    private List<Long> roomCodes;

    private BigDecimal buildingArea;

    private BigDecimal actualArea;
}
