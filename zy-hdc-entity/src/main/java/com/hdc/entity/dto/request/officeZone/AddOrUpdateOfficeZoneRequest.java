package com.hdc.entity.dto.request.officeZone;

import com.hdc.entity.po.baseInfo.OfficeZonePo;
import com.hdc.entity.po.baseInfo.ShopZonePo;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author wbluokang
 */
@Data
public class AddOrUpdateOfficeZoneRequest implements Serializable {

    public OfficeZonePo model;

}
