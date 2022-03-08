package com.hdc.web.controller;

import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Controller
@RequestMapping("/community")
public class CommunityController {
    @RequestMapping("/managelist")
    public String list(Map<String,Object> output) {

        List<PlaceModel> cityModels=new ArrayList<>();
        PlaceModel cityModel0=new PlaceModel();
        cityModel0.setCode("00");
        cityModel0.setName("城市");
        cityModel0.setType("city");

        PlaceModel cityModel1=new PlaceModel();
        cityModel1.setCode("01");
        cityModel1.setName("上海");
        cityModel1.setType("city");

        PlaceModel cityModel2=new PlaceModel();
        cityModel2.setCode("01");
        cityModel2.setName("北京");
        cityModel2.setType("city");

        cityModels.add(cityModel0);
        cityModels.add(cityModel1);
        cityModels.add(cityModel2);
        output.put("cities",cityModels);




        List<PlaceModel> districtModels=new ArrayList<>();
        PlaceModel districtModel0=new PlaceModel();
        districtModel0.setCode("00");
        districtModel0.setName("行政区");
        districtModel0.setType("district");

        PlaceModel districtModel1=new PlaceModel();
        districtModel1.setCode("01");
        districtModel1.setName("杨浦区");
        districtModel1.setType("district");

        PlaceModel districtModel2=new PlaceModel();
        districtModel2.setCode("02");
        districtModel2.setName("虹口区");
        districtModel2.setType("district");

        districtModels.add(districtModel0);
        districtModels.add(districtModel1);
        districtModels.add(districtModel2);
        output.put("districts",districtModels);




        List<PlaceModel> businessZoneModels=new ArrayList<>();
        PlaceModel businessZone0=new PlaceModel();
        businessZone0.setCode("00");
        businessZone0.setName("地理片区");
        businessZone0.setType("businessZone");

        PlaceModel businessZoneModel1=new PlaceModel();
        businessZoneModel1.setCode("01");
        businessZoneModel1.setName("A区");
        businessZoneModel1.setType("businessZone");

        PlaceModel businessZoneModel2=new PlaceModel();
        businessZoneModel2.setCode("02");
        businessZoneModel2.setName("B区");
        businessZoneModel2.setType("businessZone");

        businessZoneModels.add(businessZone0);
        businessZoneModels.add(businessZoneModel1);
        businessZoneModels.add(businessZoneModel2);
        output.put("businessZones",businessZoneModels);
        return "community/managelist";
    }
}
