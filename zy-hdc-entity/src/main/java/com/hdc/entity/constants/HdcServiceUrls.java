package com.hdc.entity.constants;

public class HdcServiceUrls {

    public static final String URL_USER_LOGIN = "/authorizedUser/login";

    public static final String URL_USER_GET = "/authorizedUser/getCurrentUser";

    public static final String URL_AUTHORIZEDUSER_VERIFYPERMISSIONS="/authorizedUser/verifyPermissions";

    public static final String URL_THIRDBUSINESS_GETANJUKETOKEN="/thirdbusiness/getAnjukeToken";

    /** 获取A+ 菜单 */
    public static final String URL_THIRDBUSINESS_GETNAVIGATIONFORAPLUS="/thirdbusiness/getNavigationForAplus";

    /** A+ 退出登录 */
    public static final String URL_THIRDBUSINESS_LOGINFORAPLUS = "/thirdbusiness/loginForAplus";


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
    /** 行政区下拉 */
    public static final String URL_DICTIONARY_GETALLDISTRICT = "/district/getAllDistrict";
    /** 根据ID更新行政区信息 */
    public static final String URL_DICTIONARY_UPDATEDISTRICT = "/district/updateDistrict";

    public static final String URL_DICTIONARY_GETALLCITYINFO = "/city/getAllCityInfo";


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

    public static final String URL_GSCOPE_GETGSCOPEBYDISTRICTID = "/gscope/getGScopeByDistrictId";



    /** 地铁线搜索 */
    public static final String URL_LINE_SEARCHLINE = "/line/searchLine";
    /** 添加地铁线 */
    public static final String URL_LINE_ADDLINE = "/line/addLine";
    /** 根据地铁线ID列表批量删除地铁线 */
    public static final String URL_LINE_BATCHDELETELINE = "/line/batchDeleteLine";
    /** 检查地铁线名字是否存在 */
    public static final String URL_LINE_CHECKLINENAME = "/line/checkLineName";
    /** 根据地铁线ID查找地铁线 */
    public static final String URL_LINE_GETLINEBYID = "/line/getLineById";
    /** 根据ID更新地铁线信息 */
    public static final String URL_LINE_UPDATELINE = "/line/updateLine";

    /** 地铁站搜索 */
    public static final String URL_STATION_SEARCHSTATION = "/station/searchStation";
    /** 添加地铁站 */
    public static final String URL_STATION_ADDSTATION = "/station/addStation";
    /** 根据地铁站ID列表批量删除地铁站 */
    public static final String URL_STATION_BATCHDELETESTATION = "/station/batchDeleteStation";
    /** 检查地铁站名字是否存在 */
    public static final String URL_STATION_CHECKSTATIONNAME = "/station/checkStationName";
    /** 根据地铁站ID查找地铁站 */
    public static final String URL_STATION_GETSTATIONBYID = "/station/getStationById";
    /** 根据ID更新地铁站信息 */
    public static final String URL_STATION_UPDATESTATION = "/station/updateStation";

    /** 门店搜索 */
    public static final String URL_STORE_SEARCHSTORE = "/store/searchStore";
    /** 添加门店信息 */
    public static final String URL_STORE_ADDSTORE = "/store/addStore";
    /** 根据门店id删除门店信息 */
    public static final String URL_STORE_DELETESTORE = "/store/deleteStore";
    /** 检查门店名是否重复 */
    public static final String URL_STORE_CHECKSTORENAME = "/store/checkStoreName";
    /** 根据id查找门店信息 */
    public static final String URL_STORE_GETSTOREBYID = "/store/getStoreById";
    /** 修改门店信息 */
    public static final String URL_STORE_UPDATESTORE = "/store/updateStore";

    /** 楼盘列表分页查询 */
    public static final String URL_ESTATE_SEARCHESTATE = "/estate/searchEstate";

    public static final String URL_ESTATE_GETESTATEBYID = "/estate/getEstateById";
    public static final String URL_ESTATE_ADDESTATE = "/estate/addEstate";
    public static final String URL_ESTATE_EDITESTATE = "/estate/editEstate";
    public static final String URL_ESTATE_DELETEESTATE = "/estate/deleteEstate";
    public static final String URL_ESTATE_GETHOUSETYPEIMG = "/estate/getHouseTypeImg";
    public static final String URL_ESTATE_GETESTATESCHOOLBYESTATEID = "/estate/getEstateSchoolByEstateId";
    public static final String URL_ESTATE_DELETEESTATESCHOOL = "/estate/deleteEstateSchool";
    public static final String URL_ESTATE_ADDESTATESCHOOL = "/estate/addEstateSchool";
    public static final String URL_ESTATE_CHECKIMPORTESTATE ="/estate/checkImportEstate";
    public static final String URL_ESTATE_IMPORTESTATE ="/estate/importEstate";
    public static final String URL_ESTATE_ADDORUPDATEESTATEADVANTAGE ="/estate/addOrUpdateEstateAdvantage";
    public static final String URL_ESTATE_GETESTATEADVANTAGE ="/estate/getEstateAdvantage";



    public static final String URL_IMAGE_UPLOAD_IMG = "/image/uploadImg";
    public static final String URL_IMAGE_UPLOAD_FILE = "/image/uploadFile";

    public static final String URL_SCHOOL_SEARCH_SCHOOL = "/school/searchSchool";


    /** 添加户型图 图片*/
    public static final String URL_ESTATE_ADDSINGLEHOUSETYPEIMG = "/estate/addSingleHouseTypeImg";
    public static final String URL_ESTATE_ADDSINGLEESTATEIMG = "/estate/addSingleEstateImg";

    /** 批量添加户型图片 */
    public static final String URL_ESTATE_ADDHOUSETYPEIMG = "/estate/addHouseTypeImg";

    /** 批量添加小区 栋座图片 */
    public static final String URL_ESTATE_ADDESTATEIMG = "/estate/addEstateImg";


    /** 获取楼盘文书 */
    public static final String URL_ESTATE_GETESTATEFILEBYESTATEID = "/estate/getEstateFileByEstateId";
    /** 删除楼盘文书 */
    public static final String URL_ESTATE_DELETEESTATEFILE = "/estate/deleteEstateFile";
    /** 添加楼盘文书 */
    public static final String URL_ESTATE_ADDESTATEFILE = "/estate/addEstateFile";

    public static final String URL_ESTATE_TRANSFERESTATE = "/estate/transferEstate";

    /** 根据楼盘id获取小区图 栋座图 */
    public static final String URL_ESTATE_GETESTATEIMG = "/estate/getEstateImg";

    public static final String URL_BUILDING_SEARCHBUILDING = "/building/searchBuilding";

    public static final String URL_BUILDING_GETBUILDINGBYID = "/building/getBuildingById";

    public static final String URL_BUILDING_DELETEBUILDINGBYID = "/building/deleteBuilding";

    public static final String URL_BUILDING_BATCHMERGEBUILDING = "/building/batchMergeBuilding";

    public static final String URL_BUILDING_BATCHADDBUILDING = "/building/batchAddBuilding";

    public static final String URL_BUILDING_EDITBUILDING = "/building/editBuilding";
    public static final String URL_BUILDING_BATCHTANSFERBUILDING= "/building/batchTransferBuilding";

    public static final String URL_BUILDING_BATCHGENERATEBUILDING=       "/building/batchGenerateBuilding";

    public static final String URL_BUILDING_BATCHSETLOCKBUILDING="/building/batchSetLockBuilding";

    public static final String URL_BUILDING_UPDATEBUILDINGCOMPLETEYEAR = "/building/updateBuildingCompleteYear";

    public static final String URL_BUILDINGFLOOR_GETBUILDINGFLOORBYBUILDINGID = "/buildingFloor/getBuildingFloorByBuildingId";
    public static final String URL_BUILDINGFLOOR_GETBUILDINGFLOORBYFLOORID = "/buildingFloor/getBuildingFloorByFloorId";

    public static final String URL_BUILDINGFLOOR_ADDBUILDINGFLOOR= "/buildingFloor/addBuildingFloor";
    public static final String URL_BUILDINGFLOOR_UPDATEBUILDINGFLOOR= "/buildingFloor/updateBuildingFloor";

    public static final String URL_BUILDINGFLOOR_BATCHADDORUPDATEBUILDINGFLOOR= "/buildingFloor/batchAddOrUpdateBuildingFloor";
    public static final String URL_BUILDINGFLOOR_DELETEBUILDINGFLOOR= "/buildingFloor/deleteBuildingFloor";



    public static final String URL_HOUSE_SEARCHHOUSE = "/house/searchHouse";
    public static final String URL_HOUSE_GETHOUSEBYID = "/house/getHouseById";

    public static final String URL_HOUSE_BATCHSETLOCKHOUSE = "/house/batchSetLockHouse";
    public static final String URL_HOUSE_ADDHOUSE = "/house/addHouse";
    public static final String URL_HOUSE_EDITHOUSE = "/house/editHouse";
    public static final String URL_HOUSE_BATCHGENERATEHOUSE = "/house/batchGenerateHouse";
    public static final String URL_HOUSE_DELETEHOUSE = "/house/deleteHouse";
    public static final String URL_HOUSE_CANCELHOUSETYPEIMGLINK = "/house/cancelHouseTypeImgLink";
    public static final String URL_HOUSE_BATCHUPDATEHOUSE = "/house/batchUpdateHouse";
    public static final String URL_HOUSE_SETHOUSETYPEIMGLINK = "/house/setHouseTypeImgLink";

    public static final String URL_HOUSE_BATCHTRANSFERHOUSE =  "/house/batchTransferHouse";

    public static final String URL_HOUSE_HOUSEPROPERTYCHIEF = "/house/housePropertyChief";

    public static final String URL_HOUSE_MERGEHOUSE = "/house/mergeHouse";

    public static final String URL_HOUSE_GETHOUSETYPEIMGBYID ="/house/getHouseTypeImgById";

    /** 业务行政区搜索 */
    public static final String URL_BUSINESSDISTRICT_SEARCHBUSINESSDISTRICT = "/businessDistrict/searchBusinessDistrict";
    /** 业务行政区下拉 */
    public static final String URL_BUSINESSDISTRICT_GETALLBUSINESSDISTRICT = "/businessDistrict/getAllBusinessDistrict";
    /** 添加业务行政区 */
    public static final String URL_BUSINESSDISTRICT_ADDBUSINESSDISTRICT = "/businessDistrict/addBusinessDistrict";
    /** 根据id业务行政区 */
    public static final String URL_BUSINESSDISTRICT_DELETEBUSINESSDISTRICT = "/businessDistrict/deleteBusinessDistrict";
    /** 检查业务行政区名字是否存在 */
    public static final String URL_BUSINESSDISTRICT_CHECKBUSINESSDISTRICTNAME= "/businessDistrict/checkBusinessDistrictName";
    /** 根据id查询业务行政区 */
    public static final String URL_BUSINESSDISTRICT_GETBUSINESSDISTRICTBYID = "/businessDistrict/getBusinessDistrictById";
    /** 更新业务行政区 */
    public static final String URL_BUSINESSDISTRICT_UPDATEBUSINESSDISTRICT = "/businessDistrict/updateBusinessDistrict";
    /** 枚举搜索 */
    public static final String URL_ENUM_SEARCHENUM = "/enum/searchEnum";
    /** 枚举项搜索 */
    public static final String URL_ENUM_SEARCHENUMITEM = "/enumItem/searchEnumItem";

    /** 批量添加枚举项 */
    public static final String URL_ENUM_BATCHADDENUMITEM = "/enumItem/batchAddEnumItem";
    /** 批量修改、删除枚举项 */
    public static final String URL_ENUM_BATCHDELETEANDUPDATEENUMITEM = "/enumItem/batchDeleteAndUpdateEnumItem";
    /** 检查枚举项名字是否存在 */
    public static final String URL_ENUM_CHECKENUMITEMNAME = "/enumItem/checkEnumItemName";


    /** 日志搜索*/
    public static final String URL_OPEARTIONLOG_SEARCHOPEARTIONLOG = "/operationLog/searchByCriteria";





    /** 回收站搜索*/
    public static final String URL_RECYCLEBIN_SEARCHRECYCLEBIN = "/recycleBin/searchRecycleBins";
    /** 回收站删除*/
    public static final String URL_RECYCLEBIN_BATCHDELETEHOUSE = "/recycleBin/batchDeleteHouse";
    /** 回收站恢复*/
    public static final String URL_RECYCLEBIN_BATCHRESTOREHOUSE = "/recycleBin/batchRestoreHouse";


    /** 学校搜索*/
    public static final String URL_SCHOOL_SEARCHSCHOOL = "/school/searchSchool";
    /** 学校批量删除*/
    public static final String URL_SCHOOL_BATCHDELETE = "/school/batchDeleteSchool";
    /** 学校ID获取招生简章*/
    public static final String URL_SCHOOL_ADMISSIONS = "/school/searchSchoolAdmissions";
    /** 根据ID删除招生简章*/
    public static final String URL_SCHOOL_DELETEADMISSIONS = "/school/deleteSchoolAdmissions";
    /** 添加招生简章*/
    public static final String URL_SCHOOL_ADDADMISSIONS = "/school/addSchoolAdmissions";
    /** 根据ID获取招生简章*/
    public static final String URL_SCHOOL_ADDADMISSIONSBYID = "/school/getSchoolAdmissionsById";
    /** 更新招生简章*/
    public static final String URL_SCHOOL_UPDATEADMISSIONSBYID = "/school/updateSchoolAdmissions";
    /** 根据学校id查找学校信息*/
    public static final String URL_SCHOOL_GETSCHOOLBYID = "/school/getSchoolById";
    /** 添加学校信息*/
    public static final String URL_SCHOOL_ADDSCHOOL = "/school/addSchool";
    /** 更新学校信息*/
    public static final String URL_SCHOOL_UPDATESCHOOL = "/school/updateSchool";
    /** 获取学校图片信息*/
    public static final String URL_SCHOOL_SCHOOLIMAGEBYSCHOOLID = "/school/getSchoolImageBySchoolId";
    /** 根据学校id查找对应楼盘*/
    public static final String URL_SCHOOL_GETESTATEBYSCHOOLID = "/school/getEstateBySchoolId";
    /** 根据学校id查找对应楼盘*/
    public static final String URL_SCHOOL_ADDESTATESCHOOL = "/school/addEstateSchool";
    /** 检查学校名字是否存在*/
    public static final String URL_SCHOOL_CHECKSCHOOLNAME = "/school/checkSchoolName";
    /** 重置添加学校对应小区*/
    public static final String URL_SCHOOL_RESTADDESTATESCHOOL = "/school/restAddEstateSchool";

    public static final String URL_ANJK_REFRESHTOKEN="/gateway/token/refresh_token";

    public static final String URL_ANJK_SEARCHCOMMUNITY="/gateway/unity/community/search";
















}
