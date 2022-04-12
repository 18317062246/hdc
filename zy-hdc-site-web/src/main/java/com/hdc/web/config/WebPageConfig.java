package com.hdc.web.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Data
@Configuration()
@PropertySource(value = "application_tj.properties")
public class WebPageConfig {

    @Value("${hdc.disIsPublic}")
    public Boolean disIsPublic;

    @Value("${hdc.disHousedesignItems}")
    public Boolean disHousedesignItems;

    @Value("${hdc.disDwellingType}")
    public Boolean disDwellingType;

    @Value("${hdc.disNewProp}")
    public Boolean disNewProp;

    @Value("${hdc.agentTime}")
    public Boolean agentTime;

    @Value("${hdc.buildingPort}")
    public Boolean buildingPort;

    @Value("${hdc.semidetached}")
    public Boolean semidetached;

    @Value("${hdc.keyBoxState}")
    public Boolean keyBoxState;

    @Value("${hdc.isNewEstate}")
    public Boolean isNewEstate;

}
