package com.hdc.service.service.file;

import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.file.FileRequest;
import com.hdc.entity.dto.request.file.ImgRequest;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.service.config.UploadFileConfig;
import com.hdc.service.utils.HttpUtils;
import com.hdc.service.utils.RestTemplateUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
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
    HttpUtils httpUtils;
    @Autowired
    UploadFileConfig uploadFileConfig;
    /**
     * 上传文件
     */
    public FileResponse uploadFile(MultipartFile file) throws IOException {
        FileResponse fileResponse = new FileResponse();
        httpUtils.put(uploadFileConfig.getUploadPath(),file.getOriginalFilename(),file.getBytes());
        String fileUrl = uploadFileConfig.getFileUrl() + file.getOriginalFilename();
        fileResponse.setFileUrl(fileUrl);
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
                String[] imgSuffix = { ".jpg", ".jpeg", ".png" };

                if (!ArrayUtils.contains(imgSuffix,suffix))
                {
                    Throwable throwable = new Throwable("上传图片不在限定范围内，请重新选择！");
                    throw new RuntimeException(throwable);
                }

                if (file.getBytes().length > uploadFileConfig.getImageMaxSize())
                {
                    Throwable throwable = new Throwable("图片大小不能大于" + 102400000/1024/1024 + "M!");
                    throw new RuntimeException(throwable);
                }
                imageIO.getWidth();
                if(imageIO.getWidth() < uploadFileConfig.getImageMinWidth()){
                    Throwable throwable = new Throwable("图片宽度不能小于" + imageIO.getWidth() + "px!");
                    throw new RuntimeException(throwable);
                }
                if(imageIO.getHeight() < uploadFileConfig.getImageMinHeight()){
                    Throwable throwable = new Throwable("图片高度不能小于" + imageIO.getWidth() + "px!");
                    throw new RuntimeException(throwable);
                }
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-");
                String fileName = sdf.format(new Date()) + UUID.randomUUID().toString() + ".jpg";
                httpUtils.put(uploadFileConfig.getUploadPath(),fileName,file.getBytes());
                String fileUrl = uploadFileConfig.getFileUrl() + fileName;
                Integer statusCode = httpUtils.getStatusCode(fileUrl + "?width=1&height=1");
                if(statusCode != 200){
                    Throwable throwable = new Throwable("错误数据，请尝试重试！");
                    throw new RuntimeException(throwable);
                }
                fileResponse.setFileUrl(fileUrl);
                return fileResponse;
            }else{
                Throwable throwable = new Throwable("错误数据，请尝试重试！");
                throw new RuntimeException(throwable);
            }
    }
}