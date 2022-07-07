package com.hdc.service.utils;


import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.dto.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


@Slf4j
@Component
public class RestTemplateUtils {

    @Autowired
    private RestTemplate restTemplate;

    /**
     * 发送post请求
     *
     * @param url 请求URL地址
     */
    public <T, K> T post(String url, K data, Class<T> classType) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            return resp.getBody();

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }
    /**
     * 发送post请求
     *
     * @param url 请求URL地址
     */
    public <T, K> T postForm(String url, K data, Class<T> classType, HashMap<String,String> headPrams) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            if (!CollectionUtils.isEmpty(headPrams)) {
                Iterator iter = headPrams.entrySet().iterator();

                while (iter.hasNext()) {
                    Map.Entry entry = (Map.Entry) iter.next();
                    headers.add(entry.getKey().toString(), entry.getValue().toString());
                }
            }
            HttpEntity formEntity = null;

            if (data != null) {
                formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            } else {
                formEntity = new HttpEntity(headers);
            }
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    public <T> T postReturnStringEntity(String url, String data, Class<T> classType) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            HttpEntity formEntity = new HttpEntity(data, headers);
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    public String postReturnString(String url, String data) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            HttpEntity formEntity = new HttpEntity(data, headers);
            String resp = restTemplate.postForObject(url, formEntity, String.class);
            return resp;

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            Throwable throwable = new Throwable(ex.getMessage());
            throw new RuntimeException(throwable);
        }
    }

    /**
     * get根据url获取对象
     */
    public <T> T get(String url, Class<T> classType) {
        try {
            url = url;
            ResponseEntity<T> resp = restTemplate.getForEntity(url, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }

    public String uploadFile(String url, MultipartFile mulFile) throws IOException {
        File file = new File(mulFile.getOriginalFilename());
        FileUtils.copyInputStreamToFile(mulFile.getInputStream(), file);
        FileSystemResource resource = new FileSystemResource(file.getPath());
        MultiValueMap<String, Object> form = new LinkedMultiValueMap<>();
        form.add("file", resource); //这里file是取决于 接收端取文件的字段定义是什么。

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> files = new HttpEntity<>(form, headers);

        String filePath = null;
        try {
            filePath = restTemplate.postForObject(url, files, String.class); //这里根据实际返回的结果来设置返回类型。
        } catch (Exception e) {
            throw e;
        }
        if (file.exists()) {
            file.delete();
        }
        return filePath;
    }
}