package com.hdc.web.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
@Configuration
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

    @Value("${hdc.isShowRoomField}")
    public Boolean isShowRoomField;

}
