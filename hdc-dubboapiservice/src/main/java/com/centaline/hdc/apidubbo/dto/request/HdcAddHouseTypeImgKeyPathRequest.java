package com.centaline.hdc.apidubbo.dto.request;

import lombok.Data;

/**
 * 添加户型实勘图片，关联户型图
 **/
@Data
public class HdcAddHouseTypeImgKeyPathRequest {
    private static final long serialVersionUID = 5573832826736049152L;
    /**
     * A+ 图片地址
     **/
    public String imgPath;
    /**
     * A+ 户型图ID
     **/
    public String aPlusHouseTypeImgKeyID;
}
