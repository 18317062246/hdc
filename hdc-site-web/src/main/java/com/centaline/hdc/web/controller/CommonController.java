package com.centaline.hdc.web.controller;

import com.centaline.hdc.dubbo.impl.baseinfo.IAuthorizedUserDubboService;
import com.centaline.hdc.dubbo.impl.baseinfo.IThirdBusinessDubboService;
import com.centaline.hdc.entity.dto.DataResult;
import com.centaline.hdc.entity.dto.DockerStatusResult;
import com.centaline.hdc.entity.dto.PagingResult;
import com.centaline.hdc.entity.dto.request.anjk.SearchCommunityRequest;
import com.centaline.hdc.entity.dto.response.anjk.SearchCommunityResponse;
import com.centaline.hdc.entity.dto.response.aplus.AplusDataResult;
import com.centaline.hdc.entity.dto.response.aplus.NavigationResponse;
import com.centaline.hdc.entity.dto.response.file.FileResponse;
import com.centaline.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.centaline.hdc.utils.ConstantUtils;
import com.centaline.hdc.web.service.ImageService;
import com.centaline.hdc.web.service.CommonService;
import io.swagger.annotations.ApiOperation;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.List;

@Controller
public class CommonController {

    @Resource
    private CommonService commonService;

    @Resource
    private ImageService imageService;
    @DubboReference(interfaceClass = IThirdBusinessDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IThirdBusinessDubboService thirdBusinessDubboService;

    @DubboReference(interfaceClass = IAuthorizedUserDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IAuthorizedUserDubboService authorizedUserDubboService;

    /**
     * docker check
     */
    @ApiOperation(value = "docker check")
    @GetMapping("/common/docker-service-status-check")
    @ResponseBody
    public DockerStatusResult dockerStatusCheck() {
        DockerStatusResult result = new DockerStatusResult();
        result.setCode(200);
        result.setData("hello A+ Max Hdc");
        result.setFlag(true);
        result.setSystemException(null);
        result.setMessage("成功");
        return result;
    }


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
        return DataResult.Success(imageService.uploadFile(file));
    }

    /**
     * 上传图片
     */
    @PostMapping("/common/uploadImg")
    @ResponseBody
    public DataResult<FileResponse> uploadImg(MultipartFile file) throws IOException {
        return imageService.uploadImg(file);
    }

    /**
     * 搜索安居客小区
     * @param searchCommunityRequest
     * @return
     */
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
