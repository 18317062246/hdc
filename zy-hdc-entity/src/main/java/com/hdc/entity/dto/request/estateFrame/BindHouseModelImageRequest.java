
package com.hdc.entity.dto.request.estateFrame;

import lombok.Data;

import java.util.List;

@Data
public class BindHouseModelImageRequest {
    private List<Integer> ids;

    private List<String> roomCodes;

    private Integer state;
}
