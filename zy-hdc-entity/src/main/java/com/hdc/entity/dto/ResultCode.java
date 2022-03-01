package com.hdc.entity.dto;

/**
*Api返回状态码
**/
public enum ResultCode {

    /**
     * 全局异常
     **/
    GlobalException(-2, "GlobalException"),
    /**
     * 通用错误状态码
     **/
    Fail(-1, "Server error"),

    /**
     * 通用成功状态码
     **/
    Success(0, null),


    /**
     * 未授权
     **/
    Unauthorized(100, "Unauthorized"),
    /**
     * 未授权
     **/
    TokenIsNull(101, "token is null"),
    /**
     * 未授权
     **/
    CityIsNull(102, "cityid is null"),
    //服务异常
    SERVICE_ERROR(110, "service error"),
    //数据库处理异常
    SERVICE_DB_ERROR(110, "db service error"),

    /**
     * 用户不存在
     **/
    ParameterVerificationFailed(103, "参数校验失败"),

    /**
     * 用户不存在
     **/
    UserDoesNotExist(201, "用户不存在"),
    /**
     * 用户名密码错误
     **/
    WrongUserMameAndPassword(202, "用户名密码错误"),
    /**
     * 创建认证失败
     **/
    UserTokenCreateFail(203, "创建认证失败"),


    /**
     * 学校未找到
     **/
    SchoolNotFound(0x00000001, "学校未找到"),
    SchoolExists(0x00000002, "学校名已存在"),
    SchoolOutofDate(0x00000003, "学校已过期"),
    SchoolIdListEmpty(0x00000004, "学校列表为空"),
    SchoolAdmissionsExists(0x00000005, "学校招生简章已存在"),
    SchoolAdmissionsNotFound(0x00000006, "学校招生简章未找到"),

    /**
     * 地铁线未找到
     **/
    LineNotFound(0x00000001, "地铁线未找到"),
    /**
     * 地铁线名已存在
     **/
    LineExists(0x00000002, "地铁线名已存在"),
    /**
     * 地铁线已过期
     **/
    LineOutofDate(0x00000003, "地铁线已过期"),
    /**
     * 地铁线列表为空
     **/
    LineIdListEmpty(0x00000004, "地铁线列表为空"),
    /**
     * 地铁线不允许删除
     **/
    LineNotDelete(0x00000005, "要删除的地铁线中还有对应{0}，无法删除"),
    /**
     * 地铁站未找到
     **/
    StationNotFound(0x00000001, "地铁站未找到"),

    /**
     * 地铁站名已存在
     **/
    StationExists(0x00000002, "地铁站名已存在"),

    /**
     * 地铁站已过期
     **/
    StationOutofDate(0x00000003, "地铁站已过期"),

    /**
     * 地铁站列表为空
     **/
    StationIdListEmpty(0x00000004, "地铁站列表为空"),
    /**
     * 行政区未找到
     **/
    DistrictNotFound(0x00000001, "行政区未找到"),

    /**
     * 行政区名已存在
     **/
    DistrictExists(0x00000002, "行政区名已存在"),

    /**
     * 行政区已过期
     **/
    DistrictOutofDate(0x00000003, "行政区已过期"),

    /**
     * 行政区列表为空
     **/
    DistrictIdListEmpty(0x00000004, "行政区列表为空"),

    /**
     * 行政区下有{},无法删除
     **/
    DistrictNotDelete(0x00000005, "要删除的行政区下还有{0}，请转移后再执行此操作"),

    /**
     * 枚举项未找到
     **/
    EnumItemNotFound(0x00000001, "参数名称未找到"),

    /**
     * 枚举项名已存在
     **/
    EnumItemExists(0x00000002, "参数名称系统中已存在"),

    /**
     * 枚举项已过期
     **/
    EnumItemOutofDate(0x00000003, "参数名称已过期"),

    /**
     * 枚举项列表为空
     **/
    EnumItemIdListEmpty(0x00000004, "参数名称列表为空"),

    /**
     * 地理片区未找到
     **/
    BusinessZoneNotFound(0x00000001, "地理片区未找到"),

    /**
     * 地理片区名已存在
     **/
    BusinessZoneExists(0x00000002, "地理片区名已存在"),

    /**
     * 地理片区已过期
     **/
    BusinessZoneOutofDate(0x00000003, "地理片区已过期"),

    /**
     * 地理片区列表为空
     **/
    BusinessZoneIdListEmpty(0x00000004, "地理片区列表为空"),

    /**
     * 地理片区不允许删除
     **/
    BusinessZoneNotDelete(0x00000005, "要删除的地理片区中还有对应{0}，无法删除"),

    /**
     * 枚举未找到
     **/
    EnumNotFound(0x00000001, "枚举未找到"),

    /**
     * 枚举名已存在
     **/
    EnumExists(0x00000002, "枚举名已存在"),

    /**
     * 枚举已过期
     **/
    EnumOutofDate(0x00000003, "枚举已过期"),

    /**
     * 枚举列表为空
     **/
    EnumIdListEmpty(0x00000004, "枚举列表为空"),

    /**
     * 板块未找到
     **/
    GscopeNotFound(0x00000001, "板块未找到"),

    /**
     * 板块名已存在
     **/
    GscopeExists(0x00000002, "板块名已存在"),

    /**
     * 板块已过期
     **/
    GscopeOutofDate(0x00000003, "板块已过期"),

    /**
     * 板块列表为空
     **/
    GscopeIdListEmpty(0x00000004, "板块列表为空"),

    /**
     * 板块下有{},无法删除
     **/
    GscopeNotDelete(0x00000005, "要删除的板块下还有{0}，请转移后再执行此操作"),

    /**
     * 门店未找到
     **/
    StoreNotFound(0x00000001, "门店未找到"),

    /**
     * 门店名已存在
     **/
    StoreExists(0x00000002, "门店名已存在"),

    /**
     * 门店已过期
     **/
    StoreOutofDate(0x00000003, "门店已过期"),

    /**
     * 门店列表为空
     **/
    StoreIdListEmpty(0x00000004, "门店列表为空"),

    /**
     * 门店下有{},无法删除
     **/
    StoreNotDelete(0x00000005, "要删除的门店下还有{0}，请转移后再执行此操作"),
    RecycleBinIdListEmpty(0x00000004, "房源列表为空"),

    /**
     * 楼盘请求参数错误
     **/
    EstateParameterError(0x00000001, "楼盘请求参数错误!"),
    /**
     * 楼盘未找到
     **/
    EstateNotFound(0x00000002, "获取楼盘对象失败!"),

    /**
     * 楼盘名已存在
     **/
    EstateExists(0x00000003, "楼盘名已存在!"),

    /**
     * 导入楼盘数据,模板格式不正确
     **/
    EstateImportFormatError(0x00000004, "导入楼盘数据,模板格式不正确!"),

    /**
     * 导入楼盘数据,没有任何导入数据
     **/
    EstateImportNoData(0x00000005, "导入楼盘数据,没有任何导入数据!"),

    /**
     * 导入楼盘数据,导入数据不能超过5000行
     **/
    EstateImportMaxData(0x00000006, "导入楼盘数据,导入数据不能超过5000行!"),

    /**
     * 要删除的楼盘下还有栋座，无法删除
     **/
    EstateHasBuilding(0x00000007, "要删除的楼盘下还有栋座，无法删除!"),


    EstateORMNotFound(0x00000008, "找不到A+中对应的楼盘！"),

    EstateSetPublicFail(0x00000009, "变更楼盘公共盘状态失败"),

    EstateHouseTypeImgsInUse(0x00000010, "户型图正在使用,无法删除!"),

    EstateExistsHouseTypeImgs(0x00000011, "存在相同的户型名，操作失败!"),

    /**
     * 栋座请求参数错误
     **/
    BuildingParameterError(0x00000001, "栋座请求参数错误!"),

    /**
     * 楼盘未找到
     **/
    BuildingNotFound(0x00000002, "栋座未找到!"),

    /**
     * 栋座名已存在
     **/
    BuildingExists(0x00000003, "栋座名已存在!"),

    /**
     * 楼盘锁定，存在住宅类型栋座无法新增栋座！
     **/
    BuildingNotAdd(0x00000004, "楼盘锁定，存在住宅类型栋座无法新增栋座！"),

    /**
     * 所属栋座所在楼盘已锁定，无法编辑栋座名称！
     **/
    BuildingEstateLock(0x00000005, "所属栋座所在楼盘已锁定，无法编辑栋座名称！"),

    /**
     * 所属住宅类型栋座所在楼盘已锁定，无法变更类型！
     **/
    BuildingEstateLockNoUpdateType(0x00000006, "所属住宅类型栋座所在楼盘已锁定，无法变更类型！"),

    /**
     * 要删除的栋座下还有房间，无法删除！
     **/
    BuildingHasHouse(0x00000007, "要删除的栋座下还有房间，无法删除！"),

    /**
     * 栋座所属楼盘已锁定，无法删除住宅类型栋座！
     **/
    BuildingEstateLockNoDeleteType(0x00000008, "栋座所属楼盘已锁定，无法删除住宅类型栋座！"),


    /**
     * 该栋座已被禁止修改
     **/
    BuildingNotUpdate(0x00000009, "该栋座已被禁止修改！"),


    /**
     * 原栋座类型与目标栋座类型不相同，无法转移
     **/
    BuildingAndTargetNotType(0x00000010, "原栋座类型与目标栋座类型不相同，无法转移！"),

    /**
     * 原栋座禁止删除，无法转移
     **/
    BuildingNotDelete(0x00000011, "原栋座禁止删除，无法转移！"),

    /**
     * 目标栋座禁止新增，无法转移
     **/
    BuildingDenyAdd(0x00000012, "目标栋座禁止新增，无法转移！"),

    /**
     * 原栋座禁止删除，无法转移
     **/
    BuildingDenyDelete(0x00000013, "原栋座禁止删除，无法合并！"),

    /**
     * 存在原住宅类型栋座所属楼盘已锁定，无法转移
     **/
    BuildingInEstateLock(0x00000014, "存在原住宅类型栋座所属楼盘已锁定，无法转移！"),

    /**
     * 合并的栋座类型必须一致
     **/
    BuildingMergeEqualType(0x00000015, "合并的栋座类型必须一致！"),

    /**
     * 存在原栋座禁止删除，无法合并
     **/
    BuildingMergeNoDelete(0x00000016, "存在原栋座禁止删除，无法合并！"),

    /**
     * 存在目标栋座禁止新增，无法合并
     **/
    BuildingMergeNoAdd(0x00000017, "存在目标栋座禁止新增，无法合并！"),

    /**
     * 存在原住宅类型栋座所属楼盘已锁定，无法合并
     **/
    BuildingMergeOriginBuildingLock(0x00000018, "存在原住宅类型栋座所属楼盘已锁定，无法合并！"),

    /**
     * 存在目标住宅类型栋座所属楼盘已锁定，无法合并
     **/
    BuildingMergeTargetEstateLock(0x00000019, "存在目标住宅类型栋座所属楼盘已锁定，无法合并！"),


    BuildingORMNotFound(0x00000020, "找不到A+中对应的栋座！"),

    BuildingInTargetEstateLock(0x00000021, "目标楼盘已锁定，存在住宅栋座，无法转移！"),

    BulingNotLockUnLock(0x00000022, "楼盘锁定，栋座存在住宅类型，不能解锁锁定！"),

    BulingIsContractProperty(0x00000023, "该栋座下房间CCES已为非不可售，不能编辑！栋座Code:{0}"),

    /**
     * 房间请求参数错误
     **/
    HouseParameterError(0x00000001, "房间请求参数错误!"),

    /**
     * 当前房间已存在回收站当中，无法新增!
     **/
    HouseInRecycle(0x00000002, "当前房间已存在回收站当中，无法新增!"),

    /**
     * 房号不正确
     **/
    HouseNoError(0x00000003, "房号不正确!"),

    /**
     * 房号在栋座范围内不唯一
     **/
    HouseUniqueHouseNo(0x00000004, "房号在栋座范围内不唯一!"),

    /**
     * 房间产证名在栋座范围内不唯一
     **/
    HouseUniqueHouseRightName(0x000000016, "房间产证名在栋座范围内不唯一!"),

    HouseNotFound(0x00000005, "获取房间对象失败!"),

    /**
     * 存在被锁定房间，无法删除
     **/
    HouseLockNoDelete(0x00000006, "存在被锁定房间，无法删除!"),

    /**
     * 该楼盘的房号规则不支持批量新增
     **/
    HouseRuleNoAdd(0x00000007, "该楼盘的房号规则不支持批量新增!"),

    /**
     * 批量新增后栋座【{0}】下的房间超过最大房间数量【{1}】，不能批量新增！
     **/
    HouseMaxHouseCount(0x00000008, "批量新增后栋座【{0}】下的房间超过最大房间数量【{1}】，不能批量新增！"),

    /**
     * 房号规则必须为数字
     **/
    HouseRuleMustInt(0x00000009, "房号规则必须为数字！"),

    /**
     * 房间号不是标准的26位字母，请重新输入房间号
     **/
    HouseRoomNoNotLetter(0x00000011, "房间号不是标准的26位字母，请重新输入房间号！"),

    /**
     * 房间号字母顺序不正确，请重新输入
     **/
    HouseRoomNoNotOrder(0x00000012, "房间号字母顺序不正确，请重新输入！"),

    /**
     * 房间关联户型图不存在
     **/
    HouseTypeImgNotFound(0x00000013, "房间关联户型图不存在！"),

    /**
     * 找不到A+中对应的房间！
     **/
    HouseORMNotFound(0x00000014, "找不到A+中对应的房源！"),

    HouseDirectionNotFound(0x00000015, "找不到A+中对应的朝向！"),

    HouseIsContractProperty(0x00000016, "该房间CCES已为非不可售，不能删除！房间Code:{0}"),


    /**
     * 用户名未找到
     **/
    AuthorizedUserNotFound(0x00000001, "用户未找到!"),


    /**
     * 导入楼盘数据,模板格式不正确
     **/
    CleanImportFormatError(0x00000001, "导入楼盘数据,模板格式不正确!"),

    /**
     * 导入楼盘数据,没有任何导入数据
     **/
    CleanImportNoData(0x00000002, "导入楼盘数据,没有任何导入数据!"),

    /**
     * 导入楼盘数据,导入数据不能超过5000行
     **/
    CleanImportMaxData(0x00000003, "导入楼盘数据,导入数据不能超过5000行!"),
    /**
     * 对比结果请求参数错误
     **/
    CleanParameterError(0x00000004, "对比结果请求参数错误!"),
    /**
     * 未找到对应楼盘
     **/
    CleanNotFoundError(0x00000005, "未找到对应楼盘!"),
    /**
     * 导出楼盘清洗结果,模板文件不存在
     **/
    CleanTemplateNotFoundError(0x00000006, "导出楼盘清洗结果,模板文件不存在!"),

    /**
     * 请求参数错误!
     **/
    APlusServiceParameterError(0x00000001, "请求参数错误!"),

    /**
     * 无权限
     **/
    APlusAuthorizedUserFail(0x00000002, "无权限!"),


    /**
     * 请求异常!
     **/
    APlusServiceError(0x00000003, "请求异常!"),

    /**
     * 街道未找到
     **/
    StreetNotFound(0x00000001, "街道未找到"),

    StreetIdEmpty(0x00000002, "街道ID为空"),

    /**
     * 街道未找到
     **/
    EstateStreetNotFound(0x00000001, "小区街道关联未找到"),

    EstateIdEmpty(0x00000002, "小区ID为空"),

    EstateStreetEmpty(0x00000002, "小区街道关联为空"),

    /**
     * 街道未找到
     **/
    BuildingStreetNotFound(0x00000001, "栋座街道关联未找到"),

    BuildingIdEmpty(0x00000002, "栋座ID为空"),

    BuildingStreetEmpty(0x00000002, "栋座街道关联为空"),

    /**
     * 街道未找到
     **/
    EstateFloorNotFound(0x00000001, "楼层关联未找到"),

    EstateFloorEmpty(0x00000002, "楼层关联为空"),
    ;


    private Integer code;
    private String message;

    private ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据code获取去value
     *
     * @param code
     * @return
     */
    public static ResultCode getMsgByCode(Integer code) {
        for (ResultCode resultCode : ResultCode.values()) {
            if (resultCode.getCode().equals(code)) {
                return resultCode;
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
