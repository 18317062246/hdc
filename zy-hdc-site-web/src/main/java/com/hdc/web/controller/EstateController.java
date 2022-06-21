package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.building.EditBuildingRequest;
import com.hdc.entity.dto.request.building.GetBuildingByIdRequest;
import com.hdc.entity.dto.request.building.SearchBuildingRequest;
import com.hdc.entity.dto.request.buildingFloor.GetBuildingFloorByBuildingIdRequest;
import com.hdc.entity.dto.request.district.GetAllDistrictRequest;
import com.hdc.entity.dto.request.estate.*;
import com.hdc.entity.dto.request.line.SearchLineRequest;
import com.hdc.entity.dto.request.school.SearchSchoolRequest;
import com.hdc.entity.po.baseInfo.DistrictPo;
import com.hdc.entity.po.baseInfo.LinePo;
import com.hdc.entity.po.building.BuildingFloorPo;
import com.hdc.entity.po.building.BuildingPo;
import com.hdc.entity.po.estate.EstateFilePo;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.estate.EstateSchoolPo;
import com.hdc.entity.po.house.HouseTypeImgPo;
import com.hdc.entity.po.school.SchoolPo;
import com.hdc.web.config.AppConfig;
import com.hdc.web.service.DictionaryService;
import com.hdc.web.service.EstateService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author wbluokang
 */
@Controller
@RequestMapping("estatemanage")
public class EstateController {

    @Resource
    private EstateService estateService;

    @Resource
    private DictionaryService dictionaryService;

    @Resource
    private AppConfig appConfig;

    @GetMapping("index")
    public String index(Model model) {
        GetAllDistrictRequest request = new GetAllDistrictRequest();
        request.setDistrictNameMatch("");
        DataResult<List<DistrictPo>> dataResult = dictionaryService.getAllDistrict(request);
        model.addAttribute("districtViewModel", dataResult.getResult());
        SearchLineRequest searchLineRequest = new SearchLineRequest();
        DataResult<List<LinePo>> linePos = dictionaryService.searchLine(searchLineRequest);
        model.addAttribute("linePos", linePos.getResult());
        model.addAttribute("cityValue", appConfig.getCityInfoId());
        return "houseManage/index";
    }

    @PostMapping("searchEstate")
    @ResponseBody
    public DataResult<PageInfo<EstatePo>> searchEstate(@RequestBody SearchEstateRequest request) {
        return estateService.searchEstate(request);
    }

    @GetMapping("estatedetail")
    public String getEstateById(@RequestParam("estateId") Integer estateId, Model model) {
        model.addAttribute("estateId", estateId);
        return "houseManage/estateDetail";
    }

    @PostMapping("getEstateById")
    @ResponseBody
    public DataResult<EstatePo> getEstateById(@RequestBody GetEstateByIdRequest request) {
        return estateService.queryEstateDetail(request);
    }

    @PostMapping("searchBuilding")
    @ResponseBody
    public DataResult<PageInfo<BuildingPo>> searchBuilding(@RequestBody SearchBuildingRequest request) {
        return estateService.searchBuilding(request);
    }

    @PostMapping("getBuildingById")
    @ResponseBody
    public DataResult<BuildingPo> getBuildingById(@RequestBody GetBuildingByIdRequest request) {
        return estateService.getBuildingById(request);
    }

    @PostMapping("getBuildingFloorByBuildingId")
    @ResponseBody
    public DataResult<List<BuildingFloorPo>> getBuildingFloorByBuildingId(@RequestBody GetBuildingFloorByBuildingIdRequest request) {
        return estateService.getBuildingFloorByBuildingId(request);
    }

    @PostMapping("editBuilding")
    @ResponseBody
    public DataResult<Boolean> editBuilding(@RequestBody EditBuildingRequest request) {
        return estateService.editBuilding(request);
    }

    @PostMapping("getEstateSchoolByEstateId")
    @ResponseBody
    public DataResult<List<EstateSchoolPo>> getEstateSchoolByEstateId(@RequestBody GetEstateSchoolByEstateIdRequest request) {
        return estateService.getEstateSchoolByEstateId(request);
    }

    @PostMapping("deleteEstateSchool")
    @ResponseBody
    public DataResult<Boolean> deleteEstateSchool(@RequestBody DeleteEstateSchoolRequest request) {
        return estateService.deleteEstateSchool(request);
    }

    @PostMapping("addEstateSchool")
    @ResponseBody
    public DataResult<Boolean> addEstateSchool(@RequestBody AddEstateSchoolRequest request) {
        return estateService.addEstateSchool(request);
    }

    @PostMapping("searchSchool")
    @ResponseBody
    public DataResult<PageInfo<SchoolPo>> searchSchool(@RequestBody SearchSchoolRequest request) {
        return estateService.searchSchool(request);
    }

    @PostMapping("getEstateFileByEstateId")
    @ResponseBody
    public DataResult<List<EstateFilePo>> getEstateFileByEstateId(@RequestBody GetAllEstateFileRequest request) {
        return estateService.getEstateFileByEstateId(request);
    }

    @PostMapping("addEstateFile")
    @ResponseBody
    public DataResult<Boolean> addEstateFile(@RequestBody AddEstateFileRequest request) {
        return estateService.addEstateFile(request);
    }

    @PostMapping("deleteEstateFile")
    @ResponseBody
    public DataResult<Boolean> deleteEstateFile(@RequestBody DeleteEstateFileRequest request) {
        return estateService.deleteEstateFile(request);
    }

    @PostMapping("getEstateImg")
    @ResponseBody
    public DataResult<List<EstateImgPo>> getEstateImg(@RequestBody GetEstateImgReguest request) {
        return estateService.getEstateImg(request);
    }

    @PostMapping("getHouseTypeImg")
    @ResponseBody
    public DataResult<List<HouseTypeImgPo>> getHouseTypeImg(@RequestBody GetHouseTypeImgReguest request) {
        return estateService.getHouseTypeImg(request);
    }

    @PostMapping("addSingleHouseTypeImg")
    @ResponseBody
    public DataResult<Boolean> addSingleHouseTypeImg(@RequestBody AddSingleHouseTypeImgRequest request) {
        return estateService.addSingleHouseTypeImg(request);
    }

    @PostMapping("addSingleEstateImg")
    @ResponseBody
    public DataResult<Boolean> addSingleEstateImg(@RequestBody AddSingleEstateImgRequest request) {
        return estateService.addSingleEstateImg(request);
    }

    @PostMapping("addHouseTypeImg")
    @ResponseBody
    public DataResult<Boolean> addHouseTypeImg(@RequestBody AddHouseTypeImgRequest request) {
        return estateService.addHouseTypeImg(request);
    }

    @PostMapping("addEstateImg")
    @ResponseBody
    public DataResult<Boolean> addEstateImg(@RequestBody AddEstateImgRequest request) {
        return estateService.addEstateImg(request);
    }

    @PostMapping("editEstate")
    @ResponseBody
    public DataResult<Boolean> editEstate(@RequestBody EditEstateRequest request) {
        return estateService.editEstate(request);
    }

    @PostMapping("addOrUpdateEstateAdvantage")
    @ResponseBody
    public DataResult<Boolean> addOrUpdateEstateAdvantage(@RequestBody AddOrUpdateEstateAdvantageRequest request) {
        return estateService.addOrUpdateEstateAdvantage(request);
    }

    @PostMapping("getEstateAdvantage")
    @ResponseBody
    public DataResult<String> getEstateAdvantage(@RequestBody GetEstateAdvantageRequest request) {
        return estateService.getEstateAdvantage(request);
    }

}
