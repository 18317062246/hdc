package com.hdc.dubbo.impl.file;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.response.file.FileResponse;
import org.springframework.web.multipart.MultipartFile;


/**
 * 上传文件服务接
 * */
public interface IImageDubboService {
    /**
     * 上传文件
     */
    DataResult<FileResponse> uploadFile(MultipartFile file);

    /**
     * 上传图片
     */
    DataResult<FileResponse> uploadImg(MultipartFile file);
}