package com.hdc.entity.po.OperationLog.Enum;

public enum FunctionModuleEnum {

    /**
     * 楼盘管理
     * */
    EstateManager("EstateManager","楼盘管理", 10),
    /**
     * 字典参数
     * */
    DictionaryParam("DictionaryParam","字典参数", 20),
    /**
     * 导出/导入数据
     * */
    ExportOrImportData("ExportOrImportData","导出/导入数据", 30),
    //回收站
    RecycleBin("RecycleBin","回收站", 40),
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

    private FunctionModuleEnum(String key, String message, Integer value) {
        this.value = value;
        this.message = message;
        this.key = key;
    }

    /**
     * 根据code获取去value
     *
     * @return
     */
    public static FunctionModuleEnum getMessageByValue(Integer value) {
        for (FunctionModuleEnum resultCode : FunctionModuleEnum.values()) {
            if (resultCode.getValue().equals(value)) {
                return resultCode;
            }
        }
        return null;
    }
}