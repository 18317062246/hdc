package com.hdc.service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceAppConfig {
    @Value("${hdc.server.city.id}")
    public Integer cityId;
    @Value("${hdc.server.city.shortename}")
    public String cityShortEname;
    @Value("${hdc.server.city.cname}")
    public String cityCname;
    @Value("${hdc.server.city.enname}")
    public String cityEnName;
    @Value("${hdc.server.city.corporationKeyId}")
    public String cityCorporationKeyId;
    /**
     * 是否校验权限
     * */
    @Value("${hdc.server.verifypermission}")
    public Boolean verifyPermission;



    /**
     * A+接口
     * */
    @Value("${hdc.server.api.aPlusApi}")
    public String URL_APlusApi;
//    /**
//     * A+权限接口
//     * */
//    @Value("${hdc.server.api.aPlusRoleApi}")
//    public String URL_APlusRoleApi;

    /**
     * 第三方认证
     * */
    @Value("${hdc.third.auth.username}")
    public String THIRD_AUTH_USERNAME;
    /**
     * 第三方认证
     * */
    @Value("${hdc.third.auth.password}")
    public String THIRD_AUTH_PASSWORD;

    /**
     * 第三方认证 公钥
     * */
    @Value("${hdc.third.auth.public.key}")
    public String THIRD_AUTH_PUBLIC_KEY;
    /**
     * 第三方认证 私钥
     * */
    @Value("${hdc.third.auth.private.key}")
    public String THIRD_AUTH_PRIVATE_KEY;
}
