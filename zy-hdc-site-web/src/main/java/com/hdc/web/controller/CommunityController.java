package com.hdc.web.controller;


import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.community.DeleteCommunityRequest;
import com.hdc.entity.dto.request.community.QueryCommunityInfoListRequest;
import com.hdc.entity.vo.BusinessZoneView;
import com.hdc.entity.vo.CommunityDetailView;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.DistrictView;
import com.hdc.web.service.CommunityService;
import com.hdc.web.service.DictionaryService;
import lombok.Data;
import lombok.var;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/community")
public class CommunityController {

    @Autowired
    private DictionaryService dictionaryService;

    @Autowired
    private CommunityService communityService;

    @RequestMapping("/manage/list")
    public String queryManagelist(Model output) {
        output.addAttribute("Title","大盘列表");
        return "community/managelist";
    }


    @RequestMapping("/manage/edit")
    public String editManageInfo(Model output,Integer estateID) {
        output.addAttribute("Title",estateID==null?"大盘新增":"大盘编辑");
        return "community/manageedit";
    }

    @PostMapping("/info/list")
    @ResponseBody
    public PagingResult<CommunityInfoView> queryCommunityInfoList(@RequestBody QueryCommunityInfoListRequest request) {
        PagingResult<CommunityInfoView> pagingResult = communityService.queryCommunityInfos(request);
        return pagingResult;
    }

    @PostMapping("/detail")
    @ResponseBody
    public DataResult<CommunityDetailView> queryCommunityDetail(Integer estateID) {
        DataResult<CommunityDetailView> dataResult = communityService.queryCommunityDetail(estateID);
        return dataResult;
    }

    @PostMapping("/detail/edit")
    @ResponseBody
    public DataResult<Boolean> editCommunityDetail(@RequestBody CommunityDetailView communityDetailView) {
        DataResult<Boolean> dataResult = communityService.editCommunityDetail(communityDetailView);
        return dataResult;
    }

    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteCommunity(@RequestBody DeleteCommunityRequest request){
        return communityService.deleteCommunity(request);
    }

}
