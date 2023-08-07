package com.centaline.hdc.entity.dto.response.estate;

import com.centaline.hdc.entity.po.estate.EstateAddressPo;
import lombok.Data;

import java.util.List;

/**
 * 楼盘地址列表响应
 **/
@Data
public class GetEstateAddressByIdsResponse {
    public List<EstateAddressPo> estateAddressPoList;
}
