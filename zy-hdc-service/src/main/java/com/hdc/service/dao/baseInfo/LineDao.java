package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.request.line.CheckLineNameRequest;
import com.hdc.entity.dto.request.line.SearchLineRequest;
import com.hdc.entity.po.baseInfo.LinePo;
import com.hdc.entity.po.criteria.LineCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.LineMapper;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class LineDao implements IBaseDao<LinePo, Integer> {

    @Resource
    private LineMapper lineMapper;
    @Resource
    private AuthUserUtils authUserUtils;


    @Override
    public LinePo insert(LinePo t) {
        t.setCreateTime(new Date());
        Integer result = lineMapper.insert(t);
        return result > 0 ? t : null;
    }

    @Override
    public Integer markForDelete(Integer s) {
        return null;
    }

    @Override
    public Integer updateById(LinePo t) {
        t.setUpdateTime(new Date());
        return lineMapper.updateById(t);
    }

    @Override
    public LinePo getById(Integer s) {
        return lineMapper.getById(s);
    }


    public Boolean checkLineName(CheckLineNameRequest request) {
        Integer checkName = lineMapper.checkLineName(request.getLineName(),request.getLineId(),authUserUtils.getCurrentCityId());
        return checkName == 0;
    }

    public Integer getByCityAndLine(LinePo linePo) {
        return lineMapper.getByCityAndLine(linePo);
    }

    public Integer batchDeleteLine(List<Integer> list) {
        return lineMapper.batchDeleteLine(list);
    }

    public List<Integer> filterIds(List<Integer> collect) {
        return lineMapper.filterIds(collect);
    }

    public List<String>  checkDelete(List<Integer> ids) {
        return  lineMapper.checkDelete(ids);
    }

    public List<LinePo> SearchByCriteria(LineCriteria request){
        return  lineMapper.searchByCriteria(request);
    }
}
