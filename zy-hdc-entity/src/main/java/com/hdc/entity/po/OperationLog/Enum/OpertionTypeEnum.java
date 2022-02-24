package com.hdc.entity.po.OperationLog.Enum;

public enum OpertionTypeEnum {

    /// <summary>
    /// 转移
    /// </summary>
    Transfer("Transfer", "转移", 40),

    /// <summary>
    /// 新增
    /// </summary>
    Add("Add", "新增", 10),

    /// <summary>
    /// 恢复
    /// </summary>
    Recovery("Recovery", "恢复", 110),

    /// <summary>
    /// 变更
    /// </summary>
    Change("Change", "变更", 20),

    /// <summary>
    /// 删除
    /// </summary>
    Delete("Delete", "删除", 30),

    /// <summary>
    /// 导出
    /// </summary>
    Export("Export", "导出", 100),

    /// <summary>
    /// 合并
    /// </summary>
    Merge("Merge", "合并", 50),

    /// <summary>
    /// 锁定
    /// </summary>
    Lock("Lock", "锁定", 60),

    /// <summary>
    /// 解锁
    /// </summary>
    Unlock("Unlock", "解锁", 70),

    /// <summary>
    /// 设置
    /// </summary>
    Set("Set", "设置", 80),

    /// <summary>
    /// 导入
    /// </summary>
    Import("Import", "导入", 90),

    /// <summary>
    /// 取消关联
    /// </summary>
    CancelRelated("CancelRelated", "取消关联", 120),

    /// <summary>
    /// 关联户型图
    /// </summary>
    RelatedFamilyDiagram("RelatedFamilyDiagram", "关联户型图", 130),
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

    private OpertionTypeEnum(String key,String message, Integer value) {
        this.value = value;
        this.message = message;
        this.key = key;
    }

    /**
     * 根据code获取去value
     *
     * @return
     */
    public static OpertionTypeEnum getMessageByValue(Integer value) {
        for (OpertionTypeEnum resultCode : OpertionTypeEnum.values()) {
            if (resultCode.getValue().equals(value)) {
                return resultCode;
            }
        }
        return null;
    }
}