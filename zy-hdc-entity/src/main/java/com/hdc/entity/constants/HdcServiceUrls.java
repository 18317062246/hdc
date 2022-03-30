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
    /** 根据ID更新行政区信息 */
    public static final String URL_DICTIONARY_UPDATEDISTRICT = "/district/updateDistrict";

}
