package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.request.enumItem.SearchEnumRequest;
import com.hdc.entity.po.criteria.EnumCriteria;
import com.hdc.entity.po.enumItem.EnumPo;
import com.hdc.service.dao.baseInfo.EnumDao;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 枚举Service
 * */
@Service
public class EnumService {
    @Autowired
    private EnumDao enumDao;

    /**
     * 枚举搜索
     */
    public List<EnumPo> searchEnum(SearchEnumRequest request) {
        EnumCriteria criteria=new EnumCriteria();
        BeanUtils.copyProperties(request,criteria);
        return enumDao.searchByCriteria(criteria);
    }
}