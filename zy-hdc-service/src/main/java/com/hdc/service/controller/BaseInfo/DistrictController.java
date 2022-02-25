package com.hdc.service.controller.BaseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.District.*;
import com.hdc.entity.po.BaseInfo.DistrictPo;
import com.hdc.service.service.BaseInfo.DistrictService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 行政区
 * */
@Slf4j
@Controller
@RequestMapping("District")
public class DistrictController {
    @Autowired
    private DistrictService districtService;

    @ApiOperation(value = "根据行政区ID查找行政区")
    @PostMapping("GetDistrictById")
    @ResponseBody
    public DataResult<DistrictPo> GetDistrictById(@RequestBody GetDistrictByIdRequest request) {
        return DataResult.Success(districtService.getDistrictById(request));
    }

    @ApiOperation(value = "添加行政区")
    @PostMapping("AddDistrict")
    @ResponseBody
    public DataResult<Integer> AddDistrict(@RequestBody AddDistrictRequest request) {
        return DataResult.Success(districtService.addDistrict(request));
    }

    @ApiOperation(value = "根据ID更新行政区信息")
    @PostMapping("UpdateDistrict")
    @ResponseBody
    public DataResult<Integer> UpdateDistrict(@RequestBody UpdateDistrictRequest request) {
        return DataResult.Success(districtService.updateDistrict(request));
    }

    @ApiOperation(value = "行政区搜索")
    @PostMapping("SearchDistrict")
    @ResponseBody
    public DataResult<List<DistrictPo>> SearchDistrict(@RequestBody SearchDistrictRequest request) {
        return DataResult.Success(districtService.searchDistrict(request));
    }

    @ApiOperation(value = "根据行政区ID删除行政区")
    @PostMapping("DeleteDistrictById")
    @ResponseBody
    public DataResult<Integer> DeleteDistrictById(@RequestBody DeleteDistrictByIdRequest request) {
        return DataResult.Success(districtService.deleteDistrictById(request));
    }

    @ApiOperation(value = "检查行政区名字是否存在")
    @PostMapping("CheckDistrictName")
    @ResponseBody
    public DataResult<Boolean> CheckDistrictName(@RequestBody CheckDistrictNameRequest request) {
        return DataResult.Success(districtService.checkDistrictName(request));
    }
}