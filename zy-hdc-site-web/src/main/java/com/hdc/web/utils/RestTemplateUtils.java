package com.hdc.web.utils;

import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.response.file.FileResponse;
import com.hdc.utils.ConstantUtils;
import com.hdc.utils.SHA256Utils;
import com.hdc.web.config.AppConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.LinkedHashMap;

@Slf4j
@Component
public class RestTemplateUtils {

    @Resource
    private AppConfig appConfig;
    @Autowired
    private RestTemplate restTemplate;

    /**
     * 发送post请求
     *
     * @param url 请求URL地址
     */
    public <T, K> T post(String url, K data, Class<T> classType) {
        try {
            url = appConfig.getServerUrl() + url;
            HttpHeaders headers = new HttpHeaders();
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            Cookie[] cookies = request.getCookies();
            String token = null;
            String atoken = request.getHeader(ConstantUtils.A_TOKEN);
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
                        token = cookie.getValue();
                    }
                    if(StringUtils.isEmpty(atoken)) {
                        if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
                            atoken = cookie.getValue();
                        }
                    }
                }
            }
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            if(!StringUtils.isEmpty(atoken)) {
                headers.add(ConstantUtils.A_TOKEN, atoken);
            }
            if(!StringUtils.isEmpty(token)) {
                headers.add(ConstantUtils.WEB_TOKEN, token);
            }
            headers.add(ConstantUtils.CITYID, String.valueOf(appConfig.getCityInfoId()));
            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            log.info(url);
            if(data!=null){
                log.info(JSONObject.toJSON(data).toString());
            }
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            if(resp.getBody() != null){
                log.info(JSONObject.toJSON(resp.getBody()).toString());
            }
            return resp.getBody();

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }


    public <T, K> T post58(String url, K data, Class<T> classType) {
        try {
            url=appConfig.getAnjkServerUrl()+url;
            HttpHeaders headers = new HttpHeaders();
            headers.add("Content-Type", "application/x-www-form-urlencoded");
            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            log.info(url);
            if(data!=null){
                log.info(JSONObject.toJSON(data).toString());
            }
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            if(resp.getBody() != null){
                log.info(JSONObject.toJSON(resp.getBody()).toString());
            }
            return resp.getBody();

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }

    public <T> T postFormData(String url, MultipartFile mulFile, Class<T> classType) {
        try {
            url = appConfig.getServerUrl() + url;
            HttpHeaders headers = new HttpHeaders();
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
            Cookie[] cookies = request.getCookies();
            String token = null;
            String atoken = request.getHeader(ConstantUtils.A_TOKEN);
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals(ConstantUtils.WEB_TOKEN)) {
                        token = cookie.getValue();
                    }
                    if(StringUtils.isEmpty(atoken)) {
                        if (cookie.getName().equals(ConstantUtils.A_TOKEN)) {
                            atoken = cookie.getValue();
                        }
                    }
                }
            }
            File file = new File(mulFile.getOriginalFilename());
            FileUtils.copyInputStreamToFile(mulFile.getInputStream(), file);
            FileSystemResource resource = new FileSystemResource(file.getPath());
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            if(!StringUtils.isEmpty(atoken)) {
                headers.add(ConstantUtils.A_TOKEN, atoken);
            }
            if(!StringUtils.isEmpty(token)) {
                headers.add(ConstantUtils.WEB_TOKEN, token);
            }
            headers.add(ConstantUtils.CITYID, String.valueOf(appConfig.getCityInfoId()));
            MultiValueMap<String, Object> form = new LinkedMultiValueMap<>();
            form.add("file", resource);
            HttpEntity<MultiValueMap<String, Object>> param = new HttpEntity<>(form, headers);
            ResponseEntity<T> resp = restTemplate.postForEntity(url, param, classType);
            DataResult body = (DataResult) resp.getBody();
            LinkedHashMap result = (LinkedHashMap) body.getResult();
            FileResponse fileResp = new FileResponse();
            fileResp.setFileUrl(result.get("fileUrl").toString());
            body.setResult(fileResp);
            return resp.getBody();
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }

    /**
     * get根据url获取对象
     */
    public <T> T get(String url, Class<T> classType) {
        try {
            url = appConfig.getServerUrl() + url;
            ResponseEntity<T> resp = restTemplate.getForEntity(url, classType);
            return resp.getBody();
        } catch (Exception ex) {
            log.error("请求url：" + url + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }


    public final static String HDC_TOKEN = "hdctoken";
    public final static String HDC_TOKEN_TIME_STAMP= "hdctokentimestamp";
    public final static String HDC_TOKEN_KEY = "hdctokenkey";


//    hdc.third.auth.public.key=86CD0D229D47486EA9B40514AE12EC61
//    hdc.third.auth.private.key=4919E33BEB124E7BB25D678927549B91
    /**
     * 发送post请求
     *
     * @param url 请求URL地址
     */
    public <T, K> T postHDC(String url, K data, Class<T> classType) {
        try {
            url = appConfig.getServerUrl() + url;
            HttpHeaders headers = new HttpHeaders();
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            Long timestamp=System.currentTimeMillis();
            headers.add(HDC_TOKEN, SHA256Utils.getSHA256("4919E33BEB124E7BB25D678927549B91"+ "_"+timestamp));
            headers.add(HDC_TOKEN_KEY, "86CD0D229D47486EA9B40514AE12EC61");
            headers.add(HDC_TOKEN_TIME_STAMP, timestamp.toString());
            HttpEntity formEntity = new HttpEntity(JSONObject.toJSON(data), headers);
            log.info(url);
            if(data!=null){
                log.info(JSONObject.toJSON(data).toString());
            }
            ResponseEntity<T> resp = restTemplate.postForEntity(url, formEntity, classType);
            if(resp.getBody() != null){
                log.info(JSONObject.toJSON(resp.getBody()).toString());
            }
            return resp.getBody();

        } catch (Exception ex) {
            log.error("请求url：" + url + ",参数" + JSONObject.toJSON(data) + "异常:" + ex.getMessage());
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }

}
