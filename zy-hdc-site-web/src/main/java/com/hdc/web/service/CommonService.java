package com.hdc.web.service;

import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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


}
