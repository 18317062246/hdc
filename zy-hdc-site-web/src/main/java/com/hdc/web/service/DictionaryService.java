package com.hdc.web.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.*;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.businessDistrict.*;
import com.hdc.entity.dto.request.businessZone.*;
import com.hdc.entity.dto.request.city.GetAllCityInfoRequest;
import com.hdc.entity.dto.request.district.*;
import com.hdc.entity.dto.request.enumItem.*;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.dto.request.gscope.*;
import com.hdc.entity.dto.request.line.*;
import com.hdc.entity.dto.request.station.*;
import com.hdc.entity.dto.request.store.*;
import com.hdc.entity.po.baseInfo.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.vo.*;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

@Service
public class DictionaryService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @DubboReference(interfaceClass = ICityDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ICityDubboService cityDubboService;
    @DubboReference(interfaceClass = ILineDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private ILineDubboService lineDubboService;

    @DubboReference(interfaceClass = IDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IDistrictDubboService districtDubboService;

    @DubboReference(interfaceClass = IBusinessDistrictDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessDistrictDubboService businessDistrictDubboService;

    @DubboReference(interfaceClass = IBusinessZoneDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IBusinessZoneDubboService businessZoneDubboService;

    @DubboReference(interfaceClass = IGscopeDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IGscopeDubboService gscopeDubboService;

    @DubboReference(interfaceClass = IEnumItemDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEnumItemDubboService enumItemDubboService;
    /**
     * 行政区
     * @return
     */
    public DataResult<PageInfo<DistrictPo>> searchDistrict(SearchDistrictRequest request) {
        DataResult<PageInfo<DistrictPo>> result = new DataResult<PageInfo<DistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_SEARCH_DISTRICT, request, result.getClass());
        return result;
    }

    /**
     * getDisInfoById
     *
     * @return
     */
    public DataResult<DistrictPo> getDisInfoById(GetDistrictByIdRequest request) {
        DataResult<DistrictPo> result = new DataResult<DistrictPo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_GTDISTRICTBYID, request, result.getClass());
        return result;
    }

    /**
     * districtCheck
     *
     * @return
     */
    public DataResult<Boolean> districtCheck(CheckDistrictNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_CHECKDISTRICTNAME, request, result.getClass());
        return result;
    }

    /**
     * deleteDistrictById
     *
     * @return
     */
    public DataResult<Integer> deleteDistrictById(DeleteDistrictByIdRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_DELETEDISTRICTBYID, request, result.getClass());
        return result;
    }

    /**
     * addDistrict
     *
     * @return
     */
    public DataResult<Integer> addDistrict(AddDistrictRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_ADDDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * updateDistrict
     *
     * @return
     */
    public DataResult<Integer> updateDistrict(UpdateDistrictRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_UPDATEDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * 地理片区
     * @return
     */
    public DataResult<PageInfo<BusinessZonePo>> searchBusinessZone(SearchBusinessZoneRequest request) {
        DataResult<PageInfo<BusinessZonePo>> result = new DataResult<PageInfo<BusinessZonePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_SEARCHBUSINESSZONE, request, result.getClass());
        return result;
    }

    /**
     * checkBusinessZoneName
     *
     * @return
     */
    public DataResult<Boolean> checkBusinessZoneName(CheckBusinessZoneNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_CHECKBUSINESSZONENAME, request, result.getClass());
        return result;
    }

    /**
     * addBusinessZone
     *
     * @return
     */
    public DataResult<Integer> addBusinessZone(AddBusinessZoneRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_ADDBUSINESSZONE, request, result.getClass());
        return result;
    }

    /**
     * deleteBusinessZone
     *
     * @return
     */
    public DataResult<Integer> deleteBusinessZone(DeleteBusinessZoneRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_DELETEBUSINESSZONE, request, result.getClass());
        return result;
    }

    /**
     * getBusinessZoneById
     *
     * @return
     */
    public DataResult<BusinessZonePo> getBusinessZoneById(GetBusinessZoneByIdRequest request) {
        DataResult<BusinessZonePo> result = new DataResult<BusinessZonePo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_GETBUSINESSZONEBYID, request, result.getClass());
        return result;
    }

    /**
     * updateBusinessZone
     *
     * @return
     */
    public DataResult<Integer> updateBusinessZone(UpdateBusinessZoneRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_UPDATEBUSINESSZONE, request, result.getClass());
        return result;
    }

    public DataResult<List<DistrictPo>> getAllDistrict(GetAllDistrictRequest request) {
        DataResult<List<DistrictPo>> result = new DataResult<List<DistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_GETALLDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * addGScope
     *
     * @return
     */
    public DataResult<Integer> addGScope(AddGscopeRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_ADDGSCOPE, request, result.getClass());
        return result;
    }

    /**
     * checkGScopeName
     *
     * @return
     */
    public DataResult<Boolean> checkGScopeName(CheckGscopeNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_CHECKGSCOPENAME, request, result.getClass());
        return result;
    }

    /**
     * deleteGScopeById
     *
     * @return
     */
    public DataResult<Integer> deleteGScopeById(DeleteGscopeByIdRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_DELETEGSCOPEBYID, request, result.getClass());
        return result;
    }

    /**
     * getGScopeById
     *
     * @return
     */
    public DataResult<GscopePo> getGScopeById(GetGscopeByIdRequest request) {
        DataResult<GscopePo> result = new DataResult<GscopePo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_GETGSCOPEBYID, request, result.getClass());
        return result;
    }

    /**
     * searchGScope
     *
     * @return
     */
    public DataResult<PageInfo<GscopePo>> searchGScope(SearchGscopeRequest request) {
        DataResult<PageInfo<GscopePo>> result = new DataResult<PageInfo<GscopePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_SEARCHGSCOPE, request, result.getClass());
        return result;
    }

    /**
     * updateGScope
     *
     * @return
     */
    public DataResult<Integer> updateGScope(UpdateGscopeRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_UPDATEGSCOPE, request, result.getClass());
        return result;
    }

    public DataResult<List<GscopePo>> getGScopeByDistrictId(GetGscopeByDistrictIdRequest request) {
        DataResult<List<GscopePo>> result = new DataResult<List<GscopePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_GETGSCOPEBYDISTRICTID, request, result.getClass());
        return result;
    }

    /**
     * searchLine
     *
     * @return
     */
    public DataResult<List<LinePo>> searchLine(SearchLineRequest request) {
        DataResult<List<LinePo>> result = lineDubboService.searchLine(request);
        return result;
    }

    /**
     * addLine
     *
     * @return
     */
    public DataResult<Integer> addLine(AddLineRequest request) {
        DataResult<Integer> result = lineDubboService.addLine(request);
        return result;
    }

    /**
     * batchDeleteLine
     *
     * @return
     */
    public DataResult<Integer> batchDeleteLine(BatchDeleteLineRequest request) {
        DataResult<Integer> result =lineDubboService.batchDeleteLine(request);
        return result;
    }

    /**
     * checkLineName
     *
     * @return
     */
    public DataResult<Boolean> checkLineName(CheckLineNameRequest request) {
        DataResult<Boolean> result = lineDubboService.checkLineName(request);
        return result;
    }

    /**
     * getLineById
     *
     * @return
     */
    public DataResult<LinePo> getLineById(GetLineByIdRequest request) {
        DataResult<LinePo> result = lineDubboService.getLineById(request);
        return result;
    }

    /**
     * updateLine
     *
     * @return
     */
    public DataResult<Integer> updateLine(UpdateLineRequest request) {
        DataResult<Integer> result = lineDubboService.updateLine(request);
        return result;
    }

    /**
     * searchStore
     *
     * @return
     */
    public DataResult<PageInfo<StorePo>> searchStore(SearchStoreRequest request) {
        DataResult<PageInfo<StorePo>> result = new DataResult<PageInfo<StorePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STORE_SEARCHSTORE, request, result.getClass());
        return result;
    }

    /**
     * addStore
     *
     * @return
     */
    public DataResult<Integer> addStore(AddStoreRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STORE_ADDSTORE, request, result.getClass());
        return result;
    }

    /**
     * deleteStore
     *
     * @return
     */
    public DataResult<Integer> deleteStore(DeleteStoreRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STORE_DELETESTORE, request, result.getClass());
        return result;
    }

    /**
     * checkStoreName
     *
     * @return
     */
    public DataResult<Boolean> checkStoreName(CheckStoreNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STORE_CHECKSTORENAME, request, result.getClass());
        return result;
    }

    /**
     * getStoreById
     *
     * @return
     */
    public DataResult<StorePo> getStoreById(GetStoreByIdRequest request) {
        DataResult<StorePo> result = new DataResult<StorePo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STORE_GETSTOREBYID, request, result.getClass());
        return result;
    }

    /**
     * updateStore
     *
     * @return
     */
    public DataResult<Integer> updateStore(UpdateStoreRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STORE_UPDATESTORE, request, result.getClass());
        return result;
    }

    /**
     * searchStation
     *
     * @return
     */
    public DataResult<PageInfo<StationPo>> searchStation(SearchStationRequest request) {
        DataResult<PageInfo<StationPo>> result = new DataResult<PageInfo<StationPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_SEARCHSTATION, request, result.getClass());
        return result;
    }

    /**
     * addStation
     *
     * @return
     */
    public DataResult<Integer> addStation(AddStationRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_ADDSTATION, request, result.getClass());
        return result;
    }

    /**
     * batchDeleteStation
     *
     * @return
     */
    public DataResult<Integer> batchDeleteStation(BatchDeleteStationRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_BATCHDELETESTATION, request, result.getClass());
        return result;
    }

    /**
     * checkStationName
     *
     * @return
     */
    public DataResult<Boolean> checkStationName(CheckStationNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_CHECKSTATIONNAME, request, result.getClass());
        return result;
    }

    /**
     * getStationById
     *
     * @return
     */
    public DataResult<StationPo> getStationById(GetStationByIdRequest request) {
        DataResult<StationPo> result = new DataResult<StationPo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_GETSTATIONBYID, request, result.getClass());
        return result;
    }

    /**
     * updateStation
     *
     * @return
     */
    public DataResult<Integer> updateStation(UpdateStationRequest request) {
        DataResult<Integer> result = new DataResult<Integer>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_STATION_UPDATESTATION, request, result.getClass());
        return result;
    }

    /**
     * searchBusinessDistrict
     *
     * @return
     */
    public DataResult<PageInfo<BusinessDistrictPo>> searchBusinessDistrict(SearchBusinessDistrictRequest request) {
        DataResult<PageInfo<BusinessDistrictPo>> result = new DataResult<PageInfo<BusinessDistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_SEARCHBUSINESSDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * getAllBusinessDistrict
     * 业务行政区
     * @return
     */
    public DataResult<List<BusinessDistrictPo>> getAllBusinessDistrict(GetAllBusinessDistrictRequest request) {
        DataResult<List<BusinessDistrictPo>> result = new DataResult<List<BusinessDistrictPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_GETALLBUSINESSDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * addBusinessDistrict
     *
     * @return
     */
    public DataResult<Boolean> addBusinessDistrict(AddBusinessDistrictRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_ADDBUSINESSDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * deleteBusinessDistrict
     *
     * @return
     */
    public DataResult<Boolean> deleteBusinessDistrict(DeleteBusinessDistrictRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_DELETEBUSINESSDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * checkBusinessDistrictName
     *
     * @return
     */
    public DataResult<Boolean> checkBusinessDistrictName(CheckBusinessDistrictNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_CHECKBUSINESSDISTRICTNAME, request, result.getClass());
        return result;
    }

    /**
     * getBusinessDistrictById
     *
     * @return
     */
    public DataResult<BusinessDistrictPo> getBusinessDistrictById(GetBusinessDistrictByIdRequest request) {
        DataResult<BusinessDistrictPo> result = new DataResult<BusinessDistrictPo>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_GETBUSINESSDISTRICTBYID, request, result.getClass());
        return result;
    }

    /**
     * updateBusinessDistrict
     *
     * @return
     */
    public DataResult<Boolean> updateBusinessDistrict(UpdateBusinessDistrictRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_UPDATEBUSINESSDISTRICT, request, result.getClass());
        return result;
    }

    /**
     * searchEnum
     *
     * @return
     */
    public DataResult<List<EnumPo>> searchEnum(SearchEnumRequest request) {
        DataResult<List<EnumPo>> result = new DataResult<List<EnumPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUM, request, result.getClass());
        return result;
    }


    /**
     * searchEnumItem
     *
     * @return
     */
    public DataResult<List<EnumItemPo>> searchEnumItem(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<List<EnumItemPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
        return result;
    }

    /**
     * batchAddEnumItem
     *
     * @return
     */
    public DataResult<Boolean> batchAddEnumItem(BatchAddEnumItemRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_BATCHADDENUMITEM, request, result.getClass());
        return result;
    }

    /**
     * batchDeleteAndUpdateEnumItem
     *
     * @return
     */
    public DataResult<Boolean> batchDeleteAndUpdateEnumItem(BatchDeleteAndUpdateEnumItemRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_BATCHDELETEANDUPDATEENUMITEM, request, result.getClass());
        return result;
    }

    /**
     * checkEnumItemName
     *
     * @return
     */
    public DataResult<Boolean> checkEnumItemName(CheckEnumItemNameRequest request) {
        DataResult<Boolean> result = new DataResult<Boolean>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_CHECKENUMITEMNAME, request, result.getClass());
        return result;
    }

    /**
     * searchEstate
     *
     * @return
     */
    public DataResult<PageInfo<EstatePo>> searchEstate(SearchEstateRequest request) {
        DataResult<PageInfo<EstatePo>> result = new DataResult<PageInfo<EstatePo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_SEARCHESTATE, request, result.getClass());
        return result;
    }


    /**
     * 城市
     * @return
     */
    public PagingResult<CityView> queryCities() {
        DataResult<List<CityPo>> result = cityDubboService.getAllCityInfo(new GetAllCityInfoRequest());
        return ConvertUtils.CityPosToCityViews(result) ;
    }

    /**
     * 行政区
     *
     * @return
     */
    public PagingResult<DistrictView> queryDistricts(SearchDistrictRequest request) {
        DataResult<PageInfo<DistrictPo>> result = new DataResult<PageInfo<DistrictPo>>();
        result=districtDubboService.searchDistrict(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_DICTIONARY_SEARCH_DISTRICT, request, result.getClass());
        return ConvertUtils.DistrictPosToDistrictViews(result) ;

    }

    /**
     * 官网城区
     * @param
     * @return
     */
    public PagingResult<DistrictView> queryWebDistricts(SearchBusinessDistrictRequest request) {

        DataResult<PageInfo<BusinessDistrictPo>> result = new DataResult<>();
        result=businessDistrictDubboService.searchBusinessDistrict(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSDISTRICT_SEARCHBUSINESSDISTRICT, request, result.getClass());
        return ConvertUtils.BusinessDistrictPosToDistrictViews(result) ;
    }

    /**
     * 地理片区
     *
     * @return
     */
    public PagingResult<BusinessZoneView> queryBusinessZones(SearchBusinessZoneRequest request) {
        DataResult<PageInfo<BusinessZonePo>> result = new DataResult<>();
        result = businessZoneDubboService.searchBusinessZone(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_BUSINESSZONE_SEARCHBUSINESSZONE, request, result.getClass());
        return ConvertUtils.BusinessZonePosToBusinessZoneViews(result) ;
    }

    /**
     * 板块
     *
     * @return
     */
    public PagingResult<GscopeView> queryGscopes(SearchGscopeRequest request) {
        DataResult<PageInfo<GscopePo>>  result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_GSCOPE_SEARCHGSCOPE, request, result.getClass());
        result=gscopeDubboService.searchGscope(request);
        return ConvertUtils.GscopePosToGscopeViews(result) ;
    }

    /**
     * 物业类型
     * @return
     */
    public PagingResult<EnumItemView> queryEnumItems(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<>();
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
        result=enumItemDubboService.searchEnumItem(request);
        return ConvertUtils.EnumItemPosToPropertyUsageViews(result) ;
    }

    public DataResult<List<EnumItemPo>> queryEnumItemPos(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<>();
        result=enumItemDubboService.searchEnumItem(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
        return result;
    }

    public PagingResult<EnumItemPo> queryEnumItemPosNew(SearchEnumItemRequest request) {
        DataResult<List<EnumItemPo>> result = new DataResult<>();
        result=enumItemDubboService.searchEnumItem(request);
        //result = restTemplateUtils.post(HdcServiceUrls.URL_ENUM_SEARCHENUMITEM, request, result.getClass());
        return  ConvertUtils.EnumItemPosToEnumItemPos(result);
    }

    public DataResult<List<EnumItemPo>> queryPropertyUsageEnumItemPos(List<String> propertyUsages) {
        List<EnumItemPo> enumItemPos=new ArrayList<>();
        SearchEnumItemRequest searchEnumItemRequest =new SearchEnumItemRequest();
        searchEnumItemRequest.setIsShow(true);
        searchEnumItemRequest.setEnumName("PropertyUsage");
        DataResult<List<EnumItemPo>> enumItemPosDataResult= queryEnumItemPos(searchEnumItemRequest);
        if(enumItemPosDataResult.getResultNo()==0){
            ObjectMapper objectMapper = new ObjectMapper();
            List<LinkedHashMap> linkedHashMaps=objectMapper.convertValue(enumItemPosDataResult.getResult(),List.class);

            for (LinkedHashMap linkedHashMap :linkedHashMaps){
                EnumItemPo enumItemPo= objectMapper.convertValue(linkedHashMap,EnumItemPo.class);
                String propertyUsage= propertyUsages.stream().filter(t-> Objects.equals(t, enumItemPo.getItemID().toString())).findFirst().orElse(null);
                if(propertyUsage!=null){
                    enumItemPos.add(enumItemPo);
                }
            }
            return DataResult.Success(enumItemPos);
        }
        return DataResult.Fail(enumItemPosDataResult.getResultNo(),enumItemPosDataResult.getMessage());
    }

}
