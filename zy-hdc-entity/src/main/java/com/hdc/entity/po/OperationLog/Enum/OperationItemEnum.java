package com.hdc.entity.po.OperationLog.Enum;

public enum OperationItemEnum {
    /// <summary>
    /// 导入清洗数据
    /// </summary>
    ImportCleanData("ImportCleanData","导入清洗数据", 200),

    /// <summary>
    /// 楼盘
    /// </summary>
    Estate("Estate","楼盘", 10),

    /// <summary>
    /// 地铁线路
    /// </summary>
    Line("Line","地铁线路", 110),

    /// <summary>
    /// 地铁站点
    /// </summary>
    Station("Station","地铁站点", 120),

    /// <summary>
    /// 地标
    /// </summary>
    Landmark("Landmark","地标", 130),

    /// <summary>
    /// 环路
    /// </summary>
    Loop("Loop","环路", 140),

    /// <summary>
    /// 大楼盘
    /// </summary>
    BigEstate("BigEstate","大楼盘", 150),

    /// <summary>
    /// 医院
    /// </summary>
    Hospital("Hospital","医院", 160),

    /// <summary>
    /// 公园绿地
    /// </summary>
    ParkGreenland("ParkGreenland","公园绿地", 170),

    /// <summary>
    /// 楼盘基本信息
    /// </summary>
    EstateBasicInfo("EstateBasicInfo","楼盘基本信息", 180),

    /// <summary>
    /// 导入楼盘数据
    /// </summary>
    ImportEstateData("ImportEstateData","导入楼盘数据", 190),

    /// <summary>
    /// 栋座单元
    /// </summary>
    BuildUnit("BuildUnit","栋座单元", 20),

    /// <summary>
    /// 学校
    /// </summary>
    School("School","学校", 100),

    /// <summary>
    /// 门店
    /// </summary>
    Store("Store","门店", 2000),

    /// <summary>
    /// 导出清洗数据
    /// </summary>
    ExportCleanData("ExportCleanData","导出清洗数据", 210),

    /// <summary>
    /// 恢复房源
    /// </summary>
    RecoveryEstate("RecoveryEstate","恢复房源", 220),

    /// <summary>
    /// 删除房源
    /// </summary>
    DeleteEstate("DeleteEstate","删除房源", 240),

    /// <summary>
    /// 房间
    /// </summary>
    Room("Room","房间", 30),
    /// <summary>
    /// 周边设施
    /// </summary>
    AroundFacilities("AroundFacilities","周边设施", 40),

    /// <summary>
    /// 行政区
    /// </summary>
    District("District","行政区", 50),

    /// <summary>
    /// 地理片区
    /// </summary>
    Zone("Zone","地理片区", 60),

    /// <summary>
    /// 板块
    /// </summary>
    Gscope("Gscope","板块", 70),

    /// <summary>
    /// 商圈
    /// </summary>
    Circle("Circle","商圈", 80),

    /// <summary>
    /// 临近主干道
    /// </summary>
    NearMainRoad("NearMainRoad","临近主干道", 90),

    /// <summary>
    /// 街道
    /// </summary>
    Street("Street","街道", 250),
    ;

    private Integer value;
    private String message;

    private String key;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private OperationItemEnum(String key,String message, Integer value) {
        this.value = value;
        this.message = message;
        this.key = key;
    }

    /**
     * 根据code获取去value
     *
     * @return
     */
    public static OperationItemEnum getMessageByValue(Integer value) {
        for (OperationItemEnum resultCode : OperationItemEnum.values()) {
            if (resultCode.getValue().equals(value)) {
                return resultCode;
            }
        }
        return null;
    }
}