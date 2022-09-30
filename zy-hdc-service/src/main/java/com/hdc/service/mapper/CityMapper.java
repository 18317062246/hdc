package com.hdc.service.mapper;


import com.hdc.entity.po.baseInfo.CityPo;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityMapper {

    List<CityPo> getAll();

    CityPo getByCityID(int cityID);
}
