package com.hdc.web.service;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.building.EditBuildingRequest;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.hdc.entity.dto.request.estate.*;
import com.hdc.entity.dto.request.school.SearchSchoolRequest;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.estate.EstateFilePo;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.house.HouseTypeImgPo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstateService {

    @Autowired
    private RestTemplateUtils restTemplateUtils;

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

    public DataResult<EstatePo> queryEstateDetail(GetEstateByIdRequest request){

        DataResult<EstatePo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEBYID, request, result.getClass());
        return result;
    }

    public DataResult<PageInfo<BuildingPo>> searchBuilding(SearchBuildingRequest request) {
        DataResult<PageInfo<BuildingPo>> result = new DataResult<PageInfo<BuildingPo>>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_SEARCHBUILDING, request, result.getClass());
        return result;
    }

    public DataResult<BuildingPo> getBuildingById(GetBuildingByIdRequest request) {
        DataResult<BuildingPo>  result = new DataResult<BuildingPo> ();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_GETBUILDINGBYID, request, result.getClass());
        return result;
    }

    public DataResult<List<BuildingFloorPo>> getBuildingFloorByBuildingId(GetBuildingFloorByBuildingIdRequest request) {
        DataResult<List<BuildingFloorPo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDINGFLOOR_GETBUILDINGFLOORBYBUILDINGID, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> editBuilding(EditBuildingRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_BUILDING_EDITBUILDING, request, result.getClass());
        return result;
    }

    public DataResult<List<EstateSchoolPo>> getEstateSchoolByEstateId(GetEstateSchoolByEstateIdRequest request) {
        DataResult<List<EstateSchoolPo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATESCHOOLBYESTATEID, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteEstateSchool(DeleteEstateSchoolRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_DELETEESTATESCHOOL, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addEstateSchool(AddEstateSchoolRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDESTATESCHOOL, request, result.getClass());
        return result;
    }

    public DataResult<PageInfo<SchoolPo>> searchSchool(SearchSchoolRequest request) {
        DataResult<PageInfo<SchoolPo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_SCHOOL_SEARCH_SCHOOL, request, result.getClass());
        return result;
    }

    public DataResult<List<EstateFilePo>> getEstateFileByEstateId(GetAllEstateFileRequest request) {
        DataResult<List<EstateFilePo>> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEFILEBYESTATEID, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addEstateFile(AddEstateFileRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDESTATEFILE, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> deleteEstateFile(DeleteEstateFileRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_DELETEESTATEFILE, request, result.getClass());
        return result;
    }

    public DataResult<List<EstateImgPo>> getEstateImg(GetEstateImgReguest request) {
        DataResult<List<EstateImgPo>>  result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEIMG, request, result.getClass());
        return result;
    }

    public DataResult<List<HouseTypeImgPo>> getHouseTypeImg(GetHouseTypeImgReguest request) {
        DataResult<List<HouseTypeImgPo>>  result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETHOUSETYPEIMG, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addSingleHouseTypeImg(AddSingleHouseTypeImgRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDSINGLEHOUSETYPEIMG, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addSingleEstateImg(AddSingleEstateImgRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDSINGLEESTATEIMG, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addHouseTypeImg(AddHouseTypeImgRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDHOUSETYPEIMG, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addEstateImg(AddEstateImgRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDESTATEIMG, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> editEstate(EditEstateRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_EDITESTATE, request, result.getClass());
        return result;
    }

    public DataResult<Boolean> addOrUpdateEstateAdvantage(AddOrUpdateEstateAdvantageRequest request) {
        DataResult<Boolean> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_ADDORUPDATEESTATEADVANTAGE, request, result.getClass());
        return result;
    }

    public DataResult<String> getEstateAdvantage(GetEstateAdvantageRequest request) {
        DataResult<String> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_ESTATE_GETESTATEADVANTAGE, request, result.getClass());
        return result;
    }


}
