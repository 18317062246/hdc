package com.hdc.service.mapper;

import com.hdc.entity.po.Criteria.OperationLogCriteria;
import com.hdc.entity.po.OperationLog.OperationLogPo;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 操作日志
 * */
@Repository
public interface OperationLogMapper {
    /**
     * 批量插入
     * */
    Integer  batchInsert(List<OperationLogPo> list);
    /**
     * 插入
     * */
    Integer  insert(OperationLogPo info);
    /**
     * 查询
     * */

    List<OperationLogPo> searchByCriteria(OperationLogCriteria criteria);
}
