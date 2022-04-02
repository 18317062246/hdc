package com.hdc.entity.constants;

public class HdcServiceUrls {

    public static final String URL_USER_LOGIN = "/authorizedUser/login";


    /** 行政区搜索 */
    public static final String URL_DICTIONARY_SEARCH_DISTRICT = "/district/searchDistrict";
    /** 根据行政区ID查找行政区 */
    public static final String URL_DICTIONARY_GTDISTRICTBYID = "/district/gtDistrictById";
    /** 检查行政区名字是否存在 */
    public static final String URL_DICTIONARY_CHECKDISTRICTNAME = "/district/checkDistrictName";
    /** 根据行政区ID删除行政区 */
    public static final String URL_DICTIONARY_DELETEDISTRICTBYID = "/district/deleteDistrictById";
    /** 添加行政区 */
    public static final String URL_DICTIONARY_ADDDISTRICT = "/district/addDistrict";
    public static final String URL_DICTIONARY_GETALLDISTRICT = "/district/getAllDistrict";
    /** 根据ID更新行政区信息 */
    public static final String URL_DICTIONARY_UPDATEDISTRICT = "/district/updateDistrict";

    /** 添加地理片区 */
    public static final String URL_BUSINESSZONE_ADDBUSINESSZONE = "/businessZone/addBusinessZone";
    /** 搜索地理片区 */
    public static final String URL_BUSINESSZONE_SEARCHBUSINESSZONE = "/businessZone/searchBusinessZone";
    /** 更新地理片区 */
    public static final String URL_BUSINESSZONE_UPDATEBUSINESSZONE = "/businessZone/updateBusinessZone";
    /** 根据城市id和片区id查询地理片区信息 */
    public static final String URL_BUSINESSZONE_GETBUSINESSZONEBYID = "/businessZone/getBusinessZoneById";
    /** 根据地理片区id删除地理片区信息 */
    public static final String URL_BUSINESSZONE_DELETEBUSINESSZONE = "/businessZone/deleteBusinessZone";
    /** 检查地理片区名字是否存在 */
    public static final String URL_BUSINESSZONE_CHECKBUSINESSZONENAME = "/businessZone/checkBusinessZoneName";

    /** 增加板块 */
    public static final String URL_GSCOPE_ADDGSCOPE = "/gscope/addGscope";
    /** 检查板块名字是否存在 */
    public static final String URL_GSCOPE_CHECKGSCOPENAME = "/gscope/checkGscopeName";
    /** 根据板块ID删除板块信息 */
    public static final String URL_GSCOPE_DELETEGSCOPEBYID = "/gscope/deleteGscopeById";
    /** 根据板块ID查找板块信息 */
    public static final String URL_GSCOPE_GETGSCOPEBYID = "/gscope/getGscopeById";
    /** 搜索板块 */
    public static final String URL_GSCOPE_SEARCHGSCOPE = "/gscope/searchGscope";
    /** 根据城市ID和板块ID更新板块信息 */
    public static final String URL_GSCOPE_UPDATEGSCOPE = "/gscope/updateGscope";

    /** 地铁线搜索 */
    public static final String URL_LINE_SEARCHLINE = "/line/searchLine";











}
