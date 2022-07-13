package com.hdc.entity.dto.request.officeDistrict;

import com.hdc.entity.po.baseInfo.OfficeDistrictPo;
import com.hdc.entity.po.baseInfo.ShopZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class AddOrUpdateOfficeDistrictRequest implements Serializable {

    public OfficeDistrictPo model;

}
