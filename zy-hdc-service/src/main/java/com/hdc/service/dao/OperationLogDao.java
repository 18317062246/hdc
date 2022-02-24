package com.hdc.service.dao;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.po.Criteria.OperationLogCriteria;
import com.hdc.entity.po.OperationLog.OperationLog;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.OperationLogMapper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class OperationLogDao implements IBaseDao<OperationLog, Integer> {
    @Resource
    private OperationLogMapper operationLogMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 批量插入
     */
    public int batchInsert(int moduleType, int operationItem, int operationType, List<String> operationContentList) {
        if (CollectionUtils.isEmpty(operationContentList)) {
            return 0;
        }
        List<OperationLog> operationLogs = new ArrayList<OperationLog>();
        for (String str : operationContentList) {
            OperationLog temp = new OperationLog();
            temp.setCreateTime(new Date());
            temp.setCreateUser(authUserUtils.getCurrentUserInfo().getUserNo());
            temp.setOperationContent(str);
            temp.setOperationItem(operationItem);
            temp.setOperationType(operationType);
            temp.setModuleType(moduleType);
            operationLogs.add(temp);
        }
        return operationLogMapper.batchInsert(operationLogs);
    }

    /**
     * 查询
     */
    public PageInfo<OperationLog> searchByCriteria(OperationLogCriteria search) {
        search.setCityId(authUserUtils.getCurrentCityId());
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<OperationLog> resultList = operationLogMapper.searchByCriteria(search);
        PageInfo<OperationLog> pageResult = new PageInfo<OperationLog>(resultList);
        return pageResult;
    }

    /**
     * 插入
     */
    public OperationLog insert(OperationLog info) {
        info.setCreateTime(new Date());
        info.setCreateUser(authUserUtils.getCurrentUserInfo().getUserNo());
        int result = operationLogMapper.insert(info);
        return result > 0 ? info : null;
    }

    @Override
    public int markForDelete(Integer id) {
        return 0;
    }

    @Override
    public int updateById(OperationLog t) {
        return 0;
    }

    @Override
    public OperationLog getById(Integer id) {
        return null;
    }
}