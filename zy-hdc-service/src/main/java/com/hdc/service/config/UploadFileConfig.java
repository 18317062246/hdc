package com.hdc.service.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
public class UploadFileConfig {
    @Value("${hdc.upload.uploadPath}")
    public String uploadPath;
    @Value("${hdc.upload.imageUrl}")
    public String imageUrl;
    @Value("${hdc.upload.fileUrl}")
    public String fileUrl;
    @Value("${hdc.upload.imageMinHeight}")
    public Integer imageMinHeight;
    @Value("${hdc.upload.imageMinWidth}")
    public Integer imageMinWidth;
    @Value("${hdc.upload.imageMaxSize}")
    public Long imageMaxSize;
}
