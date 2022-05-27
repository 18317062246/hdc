package com.hdc.web.utils;

import com.alibaba.fastjson.JSONObject;
import com.hdc.entity.dto.ResultCode;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.config.AppConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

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
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals(ConstantUtils.TOKEN)) {
                        token = cookie.getValue();
                        break;
                    }
                }
            }
            headers.add("Accept", "application/json");
            headers.add("Accpet-Encoding", "gzip");
            headers.add("Content-Encoding", "UTF-8");
            headers.add("Content-Type", "application/json; charset=UTF-8");
            headers.add("token", token);
            headers.add("cityId", String.valueOf(appConfig.getCityInfoId()));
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
}
