
package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.util.List;

@Data
public class BindHouseTypeImageRequest {
    private List<Integer> houseTypeImgIDs;

    private List<Long> roomCodes;

    private Integer state;
}
