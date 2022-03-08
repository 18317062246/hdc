package com.hdc.web.service;

import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.vo.DistrictViewModel;
import com.hdc.web.utils.RestTemplateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DictionaryService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    public List<DistrictViewModel> queryDistricts(){
        HashMap<String, String> paramMap = new HashMap<>();
        paramMap.put("index","1");
        paramMap.put("PageSize","10000");
        PagingResult<DistrictViewModel> result = new PagingResult<DistrictViewModel>();
        result = restTemplateUtils.post("http://10.7.19.31:8013/DictionaryList/dic-districtload", paramMap, result.getClass());
        return result.getData();
    }
}
