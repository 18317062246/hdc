package com.hdc.web.controller;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.baseinfo.IRecycleBinDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.recycleBin.BatchDeleteHouseRequest;
import com.hdc.entity.dto.request.recycleBin.BatchRestoreHouseRequest;
import com.hdc.entity.dto.request.recycleBin.SearchRecycleBinRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.utils.ConstantUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("recyclebin")
public class RecycleController {
    
    @DubboReference(interfaceClass = IRecycleBinDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IRecycleBinDubboService recycleBinDubboService;
    
    @GetMapping("index")
    public String recycleBin(Model model){
        model.addAttribute("urlRouteName","RecycleBin");
        model.addAttribute("Title","回收站");
        return "recycleManage/Recycle";

    }

    @PostMapping("searchRecycleBins")
    @ResponseBody
    public DataResult<PageInfo<RecycleBinPo>> searchByCriteria(@RequestBody SearchRecycleBinRequest request){
        return recycleBinDubboService.searchRecycleBin(request);
    }

    @PostMapping("batchDeleteHouse")
    @ResponseBody
    public DataResult<Integer> batchDeleteHouse (@RequestBody BatchDeleteHouseRequest request){
        return recycleBinDubboService.batchDeleteHouse(request);
    }

    @PostMapping("batchRestoreHouse")
    @ResponseBody
    public DataResult<Integer> batchRestoreHouse (@RequestBody BatchRestoreHouseRequest request){
        return recycleBinDubboService.batchRestoreHouse(request);
    }


}
