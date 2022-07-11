package com.hdc.web.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.authorizedUser.VerifyPermissionsRequest;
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
import com.hdc.web.service.AuthorizedUserService;
import com.hdc.web.service.DictionaryService;
import com.hdc.web.service.EstateService;
import com.hdc.web.utils.IOUtils;
import com.hdc.web.utils.PdfUtil;
import com.hdc.web.utils.ZipUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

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

    @Resource
    private AuthorizedUserService authorizedUserService;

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
        VerifyPermissionsRequest verifyPermissionsRequest = new VerifyPermissionsRequest();
        String codes = "hdc.estate.manager.information.edit," +
                "hdc.estate.manager.infrastructure.edit," +
                "hdc.estate.manager.info-building.edit," +
                "hdc.estate.manager.info-school.edit," +
                "hdc.estate.manager.images.edit," +
                "hdc.estate.manager.brochure.edit," +
                "hdc.estate.manager.into-advantage.edit";
        verifyPermissionsRequest.setCodes(Arrays.asList(codes.split(",")));
        DataResult<HashMap<String, Boolean>> dataResult = authorizedUserService.verifyPermissions(verifyPermissionsRequest);
        model.addAttribute("estateId", estateId);
        if (dataResult.getResultNo() == 0) {
            model.addAttribute("verifyPermissions", JSON.toJSON(dataResult.getResult()));
        }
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

    /**
     * 下载
     */
    @RequestMapping(value = "/download", method = RequestMethod.GET)
    public void download(HttpServletResponse response, HttpServletRequest request,
                         @RequestParam("estateId") int estateId,
                         @RequestParam("imageType") int imageType) throws IOException {
        List<String> imgPaths = new ArrayList<>();
        if (imageType == 1) {
            // 户型图
            GetHouseTypeImgReguest reguest = new GetHouseTypeImgReguest();
            reguest.setEstateId(estateId);
            DataResult<List<HouseTypeImgPo>> result = estateService.getHouseTypeImg(reguest);
            String imagesStr = JSON.toJSONString(result.getResult());
            List<HouseTypeImgPo> houseTypeImgPos = JSONArray.parseArray(imagesStr, HouseTypeImgPo.class);
            imgPaths = houseTypeImgPos.stream().map(HouseTypeImgPo::getImgPath).collect(Collectors.toList());
        } else {
            GetEstateImgReguest imgRequest = new GetEstateImgReguest();
            imgRequest.setEstateId(estateId);
            imgRequest.setImgType(imageType);
            DataResult<List<EstateImgPo>> houseTypeImgPos = estateService.getEstateImg(imgRequest);
            String imagesStr = JSON.toJSONString(houseTypeImgPos.getResult());
            List<EstateImgPo> estateImgPos = JSONArray.parseArray(imagesStr, EstateImgPo.class);
            imgPaths = estateImgPos.stream().map(EstateImgPo::getImgPath).collect(Collectors.toList());
        }
        if (CollectionUtils.isEmpty(imgPaths)) {
            return;
        }
        // 配置文件下载
        response.setHeader("content-type", "application/octet-stream");
        response.setContentType("application/octet-stream");
        // 压缩包文件名
        SimpleDateFormat fileZipName = new SimpleDateFormat("yyyyMMddhhmmss");
        // 下载文件时候防止显示中文乱码 指定文件类型 .zip
        String imageString = imageType == 1 ? "户型图" : imageType == 25 ? "小区图" : "平层图";
        response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileZipName.format(new Date()).concat(imageString) + ".zip", "UTF-8"));
        ZipUtils.getZipFile(IOUtils.getByte(imgPaths), response.getOutputStream());
    }

    /**
     * 楼盘优势导出PDF
     * */
    @RequestMapping(value = "/downLoadPdf", method = RequestMethod.GET)
    public ResponseEntity<byte[]> downLoadPdf(@RequestParam("estateId") int estateId, @RequestParam("estateName") String estateName) {
        ResponseEntity<byte[]> responseEntity = null;
        try {
            HttpHeaders headers = new HttpHeaders();
            String filename = new String(estateName.concat("楼盘优势.pdf").getBytes("utf-8"), "iso-8859-1");
            headers.setContentDispositionFormData("attachment", filename);
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            GetEstateAdvantageRequest getEstateAdvantageRequest = new GetEstateAdvantageRequest();
            getEstateAdvantageRequest.setEstateId(estateId);
            String content = estateService.getEstateAdvantage(getEstateAdvantageRequest).getResult();
            String htmlContent = "<html><head></head><body style=\"font-family: SimSun;\">" + content + "</body></html>";
            byte[] bytes = PdfUtil.htmlToPdf(htmlContent);
            responseEntity = new ResponseEntity<>(bytes, headers, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return responseEntity;
    }

}
