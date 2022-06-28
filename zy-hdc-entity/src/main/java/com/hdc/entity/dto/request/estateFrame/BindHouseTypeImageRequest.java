
package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class BindHouseTypeImageRequest implements Serializable {
    private List<Integer> houseTypeImgIDs;

    private List<Long> roomCodes;

    private Integer state;
}
