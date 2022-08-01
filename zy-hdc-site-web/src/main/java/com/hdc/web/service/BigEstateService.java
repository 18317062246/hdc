package com.hdc.web.service;


import com.github.pagehelper.PageInfo;

import com.hdc.dubbo.impl.baseinfo.ICityDubboService;
import com.hdc.dubbo.impl.estate.IEstateDubboService;
import com.hdc.entity.constants.HdcServiceUrls;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.PagingResult;
import com.hdc.entity.dto.request.enumItem.SearchEnumItemRequest;
import com.hdc.entity.dto.request.estate.*;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.vo.CommunityInfoView;
import com.hdc.entity.vo.EstateFrameDetailView;
import com.hdc.utils.ConstantUtils;
import com.hdc.web.utils.ConvertUtils;
import com.hdc.web.utils.RestTemplateUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;


@Service
public class BigEstateService {
    @Autowired
    private RestTemplateUtils restTemplateUtils;

    @Autowired
    private DictionaryService dictionaryService;

    @DubboReference(interfaceClass = IEstateDubboService.class, registry = ConstantUtils.DUBBO_HDC)
    private IEstateDubboService estateDubboService;

}
