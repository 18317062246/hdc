package com.hdc.web.controller;


import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.estate.DeleteEstateRequest;
import com.hdc.entity.dto.request.estate.SearchEstateRequest;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.web.service.BigEstateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
@RequestMapping("/bigestate")
public class BigEstateController {



    @Autowired
    private BigEstateService communityService;


    @RequestMapping("/manage/list")
    public String managelist(Model output) {
        output.addAttribute("Title","大盘列表");
        return "bigestate/managelist";
    }


    @RequestMapping("/manage/edit")
    public String manageEdit(Model output,Integer estateID) {
        output.addAttribute("Title",estateID==null?"大盘新增":"大盘编辑");
        return "bigestate/manageedit";
    }

    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<CommunityInfoView> queryCommunityInfoList(@RequestBody SearchEstateRequest request) {
        PagingResult<CommunityInfoView> pagingResult = communityService.queryCommunityInfos(request);
        return pagingResult;
    }

    @PostMapping("/info/list/all")
    @ResponseBody
    public PagingResult<CommunityInfoView> queryCommunityInfoAllList(@RequestBody SearchEstateRequest request) {
        PagingResult<CommunityInfoView> pagingResult = communityService.queryCommunityAllInfos(request);
        return pagingResult;
    }


    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editCommunityDetail(@RequestBody EstateFrameDetailView communityDetailView) {
        DataResult<Boolean> dataResult = communityService.editCommunityDetail(communityDetailView);
        return dataResult;
    }

    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteCommunity(@RequestBody DeleteEstateRequest request){
        return communityService.deleteCommunity(request);
    }

}
