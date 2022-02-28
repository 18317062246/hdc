package com.hdc.service.service.baseInfo;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.operationLog.SearchOperationLogRequest;
import com.hdc.entity.po.criteria.EnumItemCriteria;
import com.hdc.entity.po.criteria.OperationLogCriteria;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.constants.HDCEnumConstants;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.po.operationLog.OperationLogPo;
import com.hdc.service.dao.baseInfo.EnumItemDao;
import com.hdc.service.dao.baseInfo.OperationLogDao;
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
            Long diff = search.getEndTime().getTime() - search.getStartTime().getTime();
            Long day = diff / ConstantUtils.N_D;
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
        log.setModuleType(operationLogItem.get(HDCEnumConstants.FUNCTION_MODULE + moduleType.getValue()));
        log.setOperationItem(operationLogItem.get(HDCEnumConstants.OPERTION_ITEM + operationItem.getValue()));
        log.setOperationType(operationLogItem.get(HDCEnumConstants.OPERTION_TYPE + operationType.getValue()));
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
        search.setIsShow(true);
        search.setPageIndex(1);
        search.setPageSize(10000);
        PageInfo<EnumItemPo> enumItemPageInfo = enumItemDao.searchByCriteria(search);
        if (enumItemPageInfo != null && !CollectionUtils.isEmpty(enumItemPageInfo.getList())) {
            for (EnumItemPo item : enumItemPageInfo.getList()) {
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
        operationLogDao.batchInsert(operationLogItem.get(HDCEnumConstants.FUNCTION_MODULE + moduleType.getValue()),
                operationLogItem.get(HDCEnumConstants.OPERTION_ITEM + operationItem.getValue()),
                operationLogItem.get(HDCEnumConstants.OPERTION_TYPE + operationType.getValue()), operationContentList);

    }
}
