package com.hdc.service.service.baseInfo;

import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.line.*;
import com.hdc.entity.po.baseInfo.LinePo;
import com.hdc.service.dao.baseInfo.LineDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
*地铁线Service
**/
@Service
public class LineService {

    @Autowired
    LineDao lineDao;

    /**
     * 根据地铁线ID查找地铁线
     **/
    public LinePo getLineById(GetLineByIdRequest request) {
        if (request.getLineId() <= 0)
        {
            throw new RuntimeException(ResultCode.LineNotFound.getCode().toString());
        }
        LinePo line = lineDao.getById(request.getLineId());
        return line;
    }

    /**
     * 添加地铁线
     **/
    public Integer addLine(AddLineRequest request) {
        return 0;
    }

    /**
     * 根据ID更新地铁线信息
     **/
    public Integer updateLine(UpdateLineRequest request) {
        return 0;
    }

    /**
     * 地铁线搜索
     **/
    public List<LinePo> searchLine(SearchLineRequest request) {
        return new ArrayList<>();
    }

    /**
     * 根据地铁线ID列表批量删除地铁线
     **/
    public Integer batchDeleteLine(BatchDeleteLineRequest request) {
        return 0;

    }

    /**
     * 检查地铁线名字是否存在
     **/
    public Boolean checkLineName(CheckLineNameRequest request) {
        return false;
    }
}
