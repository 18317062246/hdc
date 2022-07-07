package com.hdc.web.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
public class AppConfig {
//    @Value("${hdc.serverurl}")
//    private String serverUrl;
    @Value("${hdc.cookie.MaxAge}")
    private int cookieMaxAge;
    @Value("${hdc.cookie.Secure}")
    private boolean cookieSecure;
    @Value("${hdc.cityInfo.id}")
    private int cityInfoId;
    @Value("${hdc.cityInfo.shortEname}")
    private String shortEnName;
    @Value("${hdc.cityInfo.ename}")
    private String enName;
    @Value("${hdc.cityInfo.cname}")
    private String cnName;
    @Value("${hdc.third.auth.public.key}")
    private String thirdAuthPublicKey;
    @Value("${hdc.third.auth.private.key}")
    private String thirdAuthPrivateKey;

    @Value("${hdc.anjk.serverurl}")
    private String anjkServerUrl;
    @Value("${hdc.anjk.cilentSecret}")
    private String anjkCilentSecret;
    @Value("${hdc.anjk.clientID}")
    private String anjkClientID;
    @Value("${hdc.login.url}")
    private String loginUrl;
    @Value("${hdc.remove.cookieName}")
    private String cookieName;
    @Value("${hdc.remove.cookieDomain}")
    private String cookieDomain;
}
