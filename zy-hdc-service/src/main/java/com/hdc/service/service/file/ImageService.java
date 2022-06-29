package com.hdc.service.service.file;

import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.service.config.UploadFileConfig;
import com.hdc.service.utils.RestTemplateUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/**
 * 上传文件服务接
 * */
@Service
public class ImageService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;
    @Autowired
    private UploadFileConfig uploadFileConfig;

    /**
     * 上传文件
     */
    public FileResponse uploadFile(MultipartFile file) throws IOException {
        FileResponse fileResponse = new FileResponse();
        String filePath = restTemplateUtils.uploadFile(uploadFileConfig.getUploadPath(), file);
        fileResponse.setFileUrl(uploadFileConfig.getFileUrl() + filePath);
        return fileResponse;
    }

    /**
     * 上传图片【
     */
    public FileResponse uploadImg(MultipartFile file) throws IOException {
        FileResponse fileResponse = new FileResponse();
        BufferedImage imageIO = null;
        try {
            imageIO = ImageIO.read(file.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (file != null && file.getBytes().length > 0) {
            String suffix = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")).toLowerCase();
            String[] imgSuffix = {".jpg", ".jpeg", ".png"};

            if (!ArrayUtils.contains(imgSuffix, suffix)) {
                Throwable throwable = new Throwable("上传图片不在限定范围内，请重新选择！");
                throw new RuntimeException(throwable);
            }

            if (file.getBytes().length > uploadFileConfig.getImageMaxSize()) {
                Throwable throwable = new Throwable("图片大小不能大于" + uploadFileConfig.getImageMaxSize() / 1024 / 1024 + "M!");
                throw new RuntimeException(throwable);
            }
            imageIO.getWidth();
            if (imageIO.getWidth() < uploadFileConfig.getImageMinWidth()) {
                Throwable throwable = new Throwable("图片宽度不能小于" + uploadFileConfig.getImageMinWidth() + "px!");
                throw new RuntimeException(throwable);
            }
            if (imageIO.getHeight() < uploadFileConfig.getImageMinHeight()) {
                Throwable throwable = new Throwable("图片高度不能小于" + uploadFileConfig.getImageMinHeight() + "px!");
                throw new RuntimeException(throwable);
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-");

            String filePath = restTemplateUtils.uploadFile(uploadFileConfig.getUploadPath(), file);
            if (StringUtils.isEmpty(filePath)) {
                Throwable throwable = new Throwable("上传异常");
                throw new RuntimeException(throwable);
            }
            String fileUrl = uploadFileConfig.getImageUrl() + filePath;
            fileResponse.setFileUrl(fileUrl);
            return fileResponse;
        } else {
            Throwable throwable = new Throwable("上传异常");
            throw new RuntimeException(throwable);
        }
    }
}