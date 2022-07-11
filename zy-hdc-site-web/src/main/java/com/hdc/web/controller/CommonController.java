package com.hdc.web.controller;

import com.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.hdc.dubbo.impl.file.IImageDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.anjk.SearchCommunityRequest;
import com.hdc.entity.dto.response.anjk.SearchCommunityResponse;
import com.hdc.entity.dto.response.aplus.AplusDataResult;
import com.hdc.entity.dto.response.aplus.NavigationResponse;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.service.CommonService;
import org.apache.dubbo.config.annotation.DubboReference;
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

    @DubboReference(interfaceClass = IThirdBusinessDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IThirdBusinessDubboService thirdBusinessDubboService;

    @DubboReference(interfaceClass = IImageDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IImageDubboService imageDubboService;

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;


    @RequestMapping("/common/getHead")
    @ResponseBody
    public DataResult<AuthorizedUserPo> GetHead() {
        return authorizedUserDubboService.getCurrentUser();
    }

    /**
     * 上传文件
     */
    @PostMapping("/common/uploadFile")
    @ResponseBody
    public DataResult<FileResponse> uploadFile(MultipartFile file) throws IOException {
        return imageDubboService.uploadFile(file);
    }

    /**
     * 上传图片
     */
    @PostMapping("/common/uploadImg")
    @ResponseBody
    public DataResult<FileResponse> uploadImg(MultipartFile file) throws IOException {
        return imageDubboService.uploadImg(file);
    }

    @PostMapping("/common/searchanjkcommunity")
    @ResponseBody
    public PagingResult<SearchCommunityResponse.Communities> searchAnjkCommunity(@RequestBody SearchCommunityRequest searchCommunityRequest) {
        return commonService.SearchAnjkCommunity(searchCommunityRequest);
    }

    @PostMapping("/common/getNavigationForAPlus")
    @ResponseBody
    public AplusDataResult<List<NavigationResponse>> getNavigationForAPlus() {
        return thirdBusinessDubboService.getNavigationForAplus();
    }

    @PostMapping("/common/loginForAPlus")
    @ResponseBody
    public AplusDataResult<Boolean> loginForAPlus() {
        return thirdBusinessDubboService.loginForAplus();
    }

}
