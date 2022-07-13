package com.hdc.entity.dto.request.shopDistrict;

import com.hdc.entity.po.baseInfo.ShopDistrictPo;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class AddOrUpdateShopDistrictRequest implements Serializable {

    public ShopDistrictPo model;

}
