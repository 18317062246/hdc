package com.hdc.service.dubbo.file;

import com.github.pagehelper.PageInfo;
import com.hdc.dubbo.impl.clean.ICleanDubboService;
import com.hdc.dubbo.impl.file.IImageDubboService;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.clean.*;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.entity.po.clean.CleanDataDifferentPo;
import com.hdc.entity.po.clean.CleanDataDifferentResultPo;
import com.hdc.entity.po.clean.CleanPo;
import com.hdc.service.service.clean.CleanService;
import com.hdc.service.service.file.ImageService;
import io.swagger.annotations.ApiOperation;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Component
@DubboService(interfaceClass = IImageDubboService.class)
public class ImageDubboService implements IImageDubboService {
    @Autowired
    private ImageService imageService;

    /**
     * 上传文件
     */
    @Override
    public DataResult<FileResponse> uploadFile(MultipartFile file) {
        try {
            return DataResult.Success(imageService.uploadFile(file));
        } catch (Exception ex) {
            Throwable throwable = new Throwable(String.format("上传文件异常：%s", ex.getMessage().toString()));
            throw new RuntimeException(throwable);
        }
    }

    /**
     * 上传图片
     */
    @Override
    public DataResult<FileResponse> uploadImg(MultipartFile file) {
        try {
            return DataResult.Success(imageService.uploadImg(file));
        } catch (Exception ex) {
            Throwable throwable = new Throwable(String.format("上传图片异常：%s", ex.getMessage().toString()));
            throw new RuntimeException(throwable);
        }
    }
}