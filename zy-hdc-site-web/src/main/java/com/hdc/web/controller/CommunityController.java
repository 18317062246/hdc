package com.hdc.web.controller;


import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.vo.BusinessZoneView;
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

    @RequestMapping("/managelist")
    public String queryManagelist(Model output) {
/*        List<DistrictView> districtViews = dictionaryService.queryDistricts(null).getData();
        output.addAttribute("districts",districtViews);*/

/*        DistrictView districtView= districtViews.stream().findFirst().orElse(null);
        if(districtView!=null){
            DataResult<List<BusinessZoneView>> businessZoneViews=  dictionaryService.queryBusinessZones(districtView.getDistrictID().toString());
            if(businessZoneViews.getResultNo()==0){
                output.addAttribute("businessZones",businessZoneViews.getResult());
            }
        }*/
        return "community/managelist";
    }

    @PostMapping("/infolist")
    @ResponseBody
    public PagingResult<CommunityInfoView> queryCommunityInfoList(Integer pageIndex, Integer pageSize,Integer districtID,Integer zoneID,
                                                                  Integer gscopeID,String communityName) {
        PagingResult<CommunityInfoView> pagingResult = communityService.queryCommunityInfos(pageIndex, pageSize,districtID,zoneID,gscopeID,communityName);
        return pagingResult;
    }

    @PostMapping("/delete")
    @ResponseBody
    public DataResult<Boolean> deleteCommunity(@RequestParam(value = "estateIds[]")String[] estateIds){
        return communityService.deleteCommunity(estateIds);
    }

}
