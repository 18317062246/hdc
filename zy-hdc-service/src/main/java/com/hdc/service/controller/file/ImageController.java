package com.hdc.service.controller.file;

import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.request.file.FileRequest;
import com.hdc.entity.dto.request.file.ImgRequest;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.service.service.file.ImageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 上传文件服务接
 * */
@Slf4j
@Controller
@RequestMapping("image")
@Api(tags="文件")
public class ImageController {
    @Autowired
    private ImageService imageService;

    /**
     * 上传文件
     */
    @ApiOperation(value = "上传文件")
    @PostMapping("uploadFile")
    @ResponseBody
    public DataResult<FileResponse> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        return DataResult.Success(imageService.uploadFile(file));
    }

    /**
     * 上传图片
     */
    @ApiOperation(value = "上传图片")
    @PostMapping("uploadImg")
    @ResponseBody
    public DataResult<FileResponse> uploadImg(@RequestParam("file") MultipartFile file) throws IOException {
        return DataResult.Success(imageService.uploadImg(file));
    }
}