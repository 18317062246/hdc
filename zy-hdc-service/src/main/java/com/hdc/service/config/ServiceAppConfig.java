package com.hdc.service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceAppConfig {
    @Value("${hdc.server.city.id}")
    public Integer cityId;
    @Value("${hdc.server.city.shortename}")
    public String cityShortEname;
    @Value("${hdc.server.city.name}")
    public String cityShortName;
    /**
     * A+接口
     * */
    @Value("${hdc.server.api.aPlusApi}")
    public String URL_APlusApi;

}
