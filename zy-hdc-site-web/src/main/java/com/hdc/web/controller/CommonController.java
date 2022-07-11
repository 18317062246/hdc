package com.hdc.web.controller;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.anjk.SearchCommunityRequest;
import com.hdc.entity.dto.response.anjk.SearchCommunityResponse;
import com.hdc.entity.dto.response.aplus.AplusDataResult;
import com.hdc.entity.dto.response.aplus.NavigationResponse;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.web.service.CommonService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;


@Controller
public class CommonController {

    @Resource
    private CommonService commonService;

    @RequestMapping("/common/getHead")
    @ResponseBody
    public DataResult<AuthorizedUserPo> GetHead() {
        return commonService.getCurrentUser();
    }

    /**
     * 上传文件
     */
    @PostMapping("/common/uploadFile")
    @ResponseBody
    public DataResult<FileResponse> uploadFile(MultipartFile file) throws IOException {
        return commonService.uploadFile(file);
    }

    /**
     * 上传图片
     */
    @PostMapping("/common/uploadImg")
    @ResponseBody
    public DataResult<FileResponse> uploadImg(MultipartFile file) throws IOException {
        return commonService.uploadImg(file);
    }

    @PostMapping("/common/searchanjkcommunity")
    @ResponseBody
    public PagingResult<SearchCommunityResponse.Communities> searchAnjkCommunity(@RequestBody SearchCommunityRequest searchCommunityRequest) {
        return commonService.SearchAnjkCommunity(searchCommunityRequest);
    }

    @PostMapping("/common/getNavigationForAPlus")
    @ResponseBody
    public AplusDataResult<List<NavigationResponse>> getNavigationForAPlus() {
        return commonService.getNavigationForAPlus();
    }

    @PostMapping("/common/loginForAPlus")
    @ResponseBody
    public AplusDataResult<Boolean> loginForAPlus() {
        return commonService.loginForAPlus();
    }

}
