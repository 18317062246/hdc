package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.estateFrame.QueryEstateFrameBuildingInfoListRequest;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.entity.vo.EstateFrameInfoView;
import com.hdc.web.service.EstateFrameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/estateframe")
public class EstateFrameController {

    @Autowired
    private EstateFrameService estateFrameService;

    @RequestMapping("/manage/list")
    public String managelist(Model output) {
        output.addAttribute("Title","楼盘框架列表");
        return "estateframe/managelist";
    }

    @RequestMapping("/manage/edit")
    public String manageEdit(Model output,Integer estateID) {
        output.addAttribute("Title",estateID==null?"楼盘框架新增":"楼盘框架编辑");
        return "estateframe/manageedit";
    }

    @PostMapping("/detail")
    @ResponseBody
    public DataResult<EstateFrameDetailView> queryEstateFrameDetail(Integer estateID) {
        DataResult<EstateFrameDetailView> dataResult = estateFrameService.queryEstateFrameDetail(estateID);
        return dataResult;
    }

    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView estateFrameDetailView) {
        DataResult<Boolean> dataResult = estateFrameService.editEstateFrameDetail(estateFrameDetailView);
        return dataResult;
    }

    @RequestMapping("/building/list")
    public String buildinglist(Model output) {
        output.addAttribute("Title","楼盘框架栋座列表");
        return "estateframe/buildinglist";
    }

    @PostMapping("/building/info/list")
    @ResponseBody
    public PagingResult<EstateFrameInfoView> queryEstateFrameBuildingInfoList(@RequestBody QueryEstateFrameBuildingInfoListRequest request) {
        PagingResult<EstateFrameInfoView> pagingResult = estateFrameService.queryEstateFrameBuildingInfoList(request);
        return pagingResult;
    }
}
