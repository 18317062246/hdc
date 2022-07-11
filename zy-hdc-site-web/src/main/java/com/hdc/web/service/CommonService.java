package com.hdc.web.service;

import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.anjk.SearchCommunityRequest;
import com.hdc.entity.dto.response.anjk.SearchCommunityResponse;
import com.hdc.entity.dto.response.aplus.AplusDataResult;
import com.hdc.entity.dto.response.aplus.NavigationResponse;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.web.config.AppConfig;
import com.hdc.web.utils.RestTemplateUtils;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class CommonService {
    @Resource
    private AppConfig appConfig;

    @Autowired
    private RestTemplateUtils restTemplateUtils;

    public DataResult<FileResponse> uploadImg(MultipartFile request) {
        DataResult<FileResponse> result = new DataResult<>();
        result = restTemplateUtils.postFormData(HdcServiceUrls.URL_IMAGE_UPLOAD_IMG, request, result.getClass());
        return result;
    }

    public DataResult<FileResponse> uploadFile(MultipartFile request) {
        DataResult<FileResponse> result = new DataResult<>();
        result = restTemplateUtils.postFormData(HdcServiceUrls.URL_IMAGE_UPLOAD_FILE, request, result.getClass());
        return result;
    }

    public DataResult<AuthorizedUserPo> getCurrentUser() {
        DataResult<AuthorizedUserPo> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_USER_GET, null, result.getClass());
        return result;
    }


/*    public RefreshTokenResponse getAnjkToken(){
        Long timeSign=System.currentTimeMillis();
        String host = "hugopenapi.58.com";
        String signature =DigestUtils.sha1Hex(appConfig.getAnjkCilentSecret() + host + timeSign).toLowerCase();
        String data = String.format("clientId=%s&timeSign=%s&signature=%s", appConfig.getAnjkClientID(), timeSign, signature);
        RefreshTokenResponse refreshTokenResponse =new RefreshTokenResponse();
        refreshTokenResponse = restTemplateUtils.post58(HdcServiceUrls.URL_ANJK_REFRESHTOKEN, data, refreshTokenResponse.getClass());
        if(refreshTokenResponse !=null){
            if(refreshTokenResponse.refresh_token!=null){
                return refreshTokenResponse;
            }
        }
        return null;
    }*/

    public DataResult<String> getAnjkClientID(){
        DataResult<String> result = new DataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_THIRDBUSINESS_GETANJUKETOKEN, new Object(), result.getClass());
        return result;
    }

    public PagingResult<SearchCommunityResponse.Communities> SearchAnjkCommunity(SearchCommunityRequest searchCommunityRequest) {
/*        RefreshTokenResponse refreshTokenResponse = getAnjkToken();
        if (refreshTokenResponse == null || refreshTokenResponse.refresh_token == null || Objects.equals(refreshTokenResponse.refresh_token, "")) {
            return PagingResult.Fail("token error");
        }*/
        DataResult<String> result=getAnjkClientID();
        if(result==null||result.getResultNo()!=0||result.getResult()==null){
            return PagingResult.Fail("token error");
        }

        Long timeSign = System.currentTimeMillis();
        String str = appConfig.getAnjkClientID() + timeSign +result.getResult();//"95b728c41579500e71a673a13e7c0b17";// refreshTokenResponse.refresh_token;
        String tokenSign = DigestUtils.md5Hex(str);
        String url = String.format("%s?clientId=%s&timeSign=%s&tokenSign=%s&name=%s&size=50",HdcServiceUrls.URL_ANJK_SEARCHCOMMUNITY, appConfig.getAnjkClientID(), timeSign, tokenSign, searchCommunityRequest.getName());
        SearchCommunityResponse searchCommunityResponse = new SearchCommunityResponse();
        searchCommunityResponse = restTemplateUtils.post58(url, null, searchCommunityResponse.getClass());
        if (searchCommunityResponse != null && searchCommunityResponse.getCode() == 200) {
            PagingResult<SearchCommunityResponse.Communities> pagingResult = new PagingResult<>();
            pagingResult.setResultNo(0);
            if (searchCommunityResponse.getDetail() != null) {
                pagingResult.setTotalCount(searchCommunityResponse.getDetail().getTotal_count() == null ? 0 : searchCommunityResponse.getDetail().getTotal_count());
                pagingResult.setData(searchCommunityResponse.getDetail().getCommunities() == null ? new ArrayList<>() : searchCommunityResponse.getDetail().getCommunities());
            }
            return pagingResult;
        } else {
            return PagingResult.Fail(searchCommunityResponse==null?"error": searchCommunityResponse.getMessage());
        }
    }

    /** 获取A+ 菜单 */
    public AplusDataResult<List<NavigationResponse>> getNavigationForAPlus() {
        AplusDataResult<List<NavigationResponse>> result = new AplusDataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_THIRDBUSINESS_GETNAVIGATIONFORAPLUS, new Object(), result.getClass());
        return result;
    }

    /** A+ 退出登录 */
    public AplusDataResult<Boolean> loginForAPlus() {
        AplusDataResult<Boolean> result = new AplusDataResult<>();
        result = restTemplateUtils.post(HdcServiceUrls.URL_THIRDBUSINESS_LOGINFORAPLUS, new Object(), result.getClass());
        return result;
    }

}
