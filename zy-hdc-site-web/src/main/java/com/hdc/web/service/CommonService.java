package com.hdc.web.service;

import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.anjk.SearchCommunityRequest;
import com.hdc.entity.dto.response.anjk.SearchCommunityResponse;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.entity.dto.response.anjk.RefreshTokenResponse;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.web.utils.RestTemplateUtils;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Objects;

@Service
public class CommonService {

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
        result = restTemplateUtils.postFormData(HdcServiceUrls.URL_USER_GET, null, result.getClass());
        return result;
    }

    private static final String anjkCilentSecret ="1a9a242f629f5865b4d05da76c88b89d";
    private static final String anjkClientID ="12b247088e311d4efa3bc8cb91e77e20";
    public RefreshTokenResponse getAnjkToken(){
        Long timeSign=System.currentTimeMillis();
        String host = "hugopenapi.58.com";
        String signature = SHA1(anjkCilentSecret + host + timeSign).toLowerCase();
        String data = String.format("clientId=%s&timeSign=%s&signature=%s", anjkClientID, timeSign, signature);
        RefreshTokenResponse refreshTokenResponse =new RefreshTokenResponse();
        refreshTokenResponse = restTemplateUtils.post58("https://hugopenapi.58.com/gateway/token/refresh_token", data, refreshTokenResponse.getClass());
        if(refreshTokenResponse !=null){
            if(refreshTokenResponse.refresh_token!=null){
                return refreshTokenResponse;
            }
        }
        return null;
    }

    public static String encryptToMD5(String str) {
        return DigestUtils.md5Hex(str);
    }

    public PagingResult<SearchCommunityResponse.Communities> SearchCommunity(SearchCommunityRequest searchCommunityRequest) {
        RefreshTokenResponse refreshTokenResponse = getAnjkToken();
        if (refreshTokenResponse == null || refreshTokenResponse.refresh_token == null || Objects.equals(refreshTokenResponse.refresh_token, "")) {
            return PagingResult.Fail("token error");
        }
        Long timeSign = System.currentTimeMillis();
        String str = anjkClientID + timeSign + refreshTokenResponse.refresh_token;
        String tokenSign = encryptToMD5(str);
        String url = String.format("https://hugopenapi.58.com/gateway/unity/community/search?" +
                "clientId=%s&timeSign=%s&tokenSign=%s&name=%s&size=50", anjkClientID, timeSign, tokenSign, searchCommunityRequest.getName());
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

    public static String SHA1(String str) {
        char[] CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(str.getBytes());
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            int len = digest.length;
            for (int j = 0; j < len; j++) {
                sb.append(CHARS[(digest[j] >> 4) & 15]);
                sb.append(CHARS[digest[j] & 15]);
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
