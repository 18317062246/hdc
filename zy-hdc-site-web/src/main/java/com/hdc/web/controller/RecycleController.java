package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.web.service.RecycleBinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("recycleBin")
public class RecycleController {
    @Autowired
    private RecycleBinService recycleBinService;

    @GetMapping("estate-recycle-bin")
    public String recycleBin(Model model){
        model.addAttribute("urlRouteName","RecycleBin");
        model.addAttribute("Title","回收站");
        return "recycleManage/Recycle";

    }

    @PostMapping("searchRecycleBins")
    @ResponseBody
    public DataResult<PageInfo<RecycleBinPo>> searchByCriteria (@RequestBody SearchRecycleBinRequest request){
        return recycleBinService.searchByCriteria(request);
    }

    @PostMapping("batchDeleteHouse")
    @ResponseBody
    public DataResult<Integer> batchDeleteHouse (@RequestBody BatchDeleteHouseRequest request){
        return recycleBinService.batchDeleteHouse(request);
    }

    @PostMapping("batchRestoreHouse")
    @ResponseBody
    public DataResult<Integer> batchRestoreHouse (@RequestBody BatchRestoreHouseRequest request){
        return recycleBinService.batchRestoreHouse(request);
    }


}
