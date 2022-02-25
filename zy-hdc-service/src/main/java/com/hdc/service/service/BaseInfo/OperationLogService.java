package com.hdc.service.service.BaseInfo;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.OperationLog.SearchOperationLogRequest;
import com.hdc.entity.po.Criteria.EnumItemCriteria;
import com.hdc.entity.po.Criteria.OperationLogCriteria;
import com.hdc.entity.po.EnumItem.EnumItem;
import com.hdc.entity.po.EnumItem.HDCEnum;
import com.hdc.entity.po.OperationLog.Enum.FunctionModuleEnum;
import com.hdc.entity.po.OperationLog.Enum.OperationItemEnum;
import com.hdc.entity.po.OperationLog.Enum.OpertionTypeEnum;
import com.hdc.entity.po.OperationLog.OperationLogPo;
import com.hdc.service.dao.BaseInfo.EnumItemDao;
import com.hdc.service.dao.BaseInfo.OperationLogDao;
import com.hdc.utils.ConstantUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;

/**
 * 操作日志服务
 * */
@Service
public class OperationLogService {
    @Autowired
    private OperationLogDao operationLogDao;

    @Autowired
    private EnumItemDao enumItemDao;
    private static HashMap<String, Integer> operationLogItem = new HashMap<String, Integer>();

    /**
     * 查询
     */
    public PageInfo<OperationLogPo> searchByCriteria(SearchOperationLogRequest request) {
        OperationLogCriteria search = new OperationLogCriteria();
        BeanUtils.copyProperties(request, search);
        if (search.getEndTime() != null && search.getEndTime().before(new Date())) {
            search.setEndTime(new Date());
        }
        if (search.getEndTime() != null && search.getStartTime() != null) {
            long diff = search.getEndTime().getTime() - search.getStartTime().getTime();
            long day = diff / ConstantUtils.N_D;
            if (day > 30) {
                Calendar c = Calendar.getInstance();
                c.setTime(new Date());
                c.add(Calendar.DATE, -30);
                search.setEndTime(c.getTime());
            }
        }
        if (search.getEndTime() == null) {
            search.setEndTime(new Date());
        }
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        PageInfo<OperationLogPo> pageResult = operationLogDao.searchByCriteria(search);
        return pageResult;
    }

    /**
     * 添加操作日志
     */
    public void insert(FunctionModuleEnum moduleType, OperationItemEnum operationItem, OpertionTypeEnum operationType, String operationContent) {
        fillEnumItems();
        OperationLogPo log = new OperationLogPo();
        log.setModuleType(operationLogItem.get(HDCEnum.FUNCTION_MODULE + moduleType.getValue()));
        log.setOperationItem(operationLogItem.get(HDCEnum.OPERTION_ITEM + operationItem.getValue()));
        log.setOperationType(operationLogItem.get(HDCEnum.OPERTION_TYPE + operationType.getValue()));
        log.setOperationContent(operationContent);
        operationLogDao.insert(log);
    }

    /**
     * 填充字典数据
     */
    private void fillEnumItems() {
        if (!CollectionUtils.isEmpty(operationLogItem)) {
            return;
        }
        EnumItemCriteria search = new EnumItemCriteria();
        search.setShow(true);
        search.setPageIndex(1);
        search.setPageSize(10000);
        PageInfo<EnumItem> enumItemPageInfo = enumItemDao.searchByCriteria(search);
        if (enumItemPageInfo != null && !CollectionUtils.isEmpty(enumItemPageInfo.getList())) {
            for (EnumItem item : enumItemPageInfo.getList()) {
                operationLogItem.put(item.getEnumName() + item.getItemNo(), item.getItemID());
            }
        }
    }


    /**
     * 批量添加操作日志t
     **/
    public void batchInsert(FunctionModuleEnum moduleType, OperationItemEnum operationItem, OpertionTypeEnum operationType, List<String> operationContentList) {
        if (CollectionUtils.isEmpty(operationContentList)) {
            return;
        }
        List<OperationLogPo> logs = new ArrayList<OperationLogPo>();
        fillEnumItems();
        operationLogDao.batchInsert(operationLogItem.get(HDCEnum.FUNCTION_MODULE + moduleType.getValue()),
                operationLogItem.get(HDCEnum.OPERTION_ITEM + operationItem.getValue()),
                operationLogItem.get(HDCEnum.OPERTION_TYPE + operationType.getValue()), operationContentList);

    }
}
