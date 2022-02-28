package com.hdc.entity.po.school;

import lombok.Data;

@Data
public class SchoolImagePo {

    /**
     * ImageID
     **/
    public Integer imageID;
    /**
     * 学校Id
     **/
    public Integer schoolID;

    /**
     * 图片地址
     **/
    public String imagePath;

    /**
     * 图片地址
     **/
    public String imagePath120;
    /**
     * 图片地址
     **/
    public String imagePath920;

    /**
     * 是否默认
     **/
    public Boolean isDefault;

    /**
     * 是否标记删除
     **/
    public Boolean isDelete;


    /**
     * 创建时间(时间戳)
     **/
    public Long createTime;

    /**
     * 更新时间(时间戳)
     **/
    public Long updateTime;
}