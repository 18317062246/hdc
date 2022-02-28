package com.hdc.service.controller.baseInfo;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.estateFloor.AddOrUpdateEstateFloorRequest;
import com.hdc.entity.dto.request.estateFloor.GetEstateFloorByBuildingIdRequest;
import com.hdc.entity.po.estate.EstateFloorPo;
import com.hdc.service.service.baseInfo.EstateFloorService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 小区街道
 * */
@Slf4j
@Controller
@RequestMapping("estateFloor")
public class EstateFloorController {
    @Autowired
    private EstateFloorService estateFloorService;

    /**
     * 根据BuildingID查找楼层关联信息
     */
    @ApiOperation(value = "批量修改、删除枚举项")
    @PostMapping("getEstateFloorByBuildingId")
    @ResponseBody
    public DataResult<List<EstateFloorPo>> getEstateFloorByBuildingId(@RequestBody GetEstateFloorByBuildingIdRequest request) {
        return DataResult.Success(estateFloorService.getEstateFloorByBuildingId(request));
    }

    /**
     * 添加/修改/删除楼层关联信息
     */
    @ApiOperation(value = "添加/修改/删除楼层关联信息")
    @PostMapping("addOrUpdateEstateFloor")
    @ResponseBody
    public DataResult<Integer> addOrUpdateEstateFloor(@RequestBody AddOrUpdateEstateFloorRequest request) {
        return DataResult.Success(estateFloorService.addOrUpdateEstateFloor(request));
    }
}