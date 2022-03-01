package com.hdc.service.service.baseInfo;

import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.enumItem.*;
import com.hdc.entity.enums.FunctionModuleEnum;
import com.hdc.entity.enums.OperationItemEnum;
import com.hdc.entity.enums.OpertionTypeEnum;
import com.hdc.entity.po.enumItem.EnumItemPo;
import com.hdc.entity.po.enumItem.EnumItemRelationPo;
import com.hdc.service.dao.baseInfo.BusinessZoneDao;
import com.hdc.service.dao.baseInfo.EnumItemDao;
import org.apache.commons.lang3.StringUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 枚举Service
 * */
@Service
public class EnumItemService {
    @Autowired
    private EnumItemDao enumItemDao;
    @Autowired
    private OperationLogService operationLogService;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 批量添加枚举项
     */
    public Boolean batchAddEnumItem(BatchAddEnumItemRequest request) {
        if (request.getList() == null || request.getList().size() == 0) {
            throw new RuntimeException(ResultCode.EnumItemIdListEmpty.getCode().toString());
        }

        //去除重复枚举名、本地名字排重
        Integer distinctId = 0;
        List<String> distinctList = new ArrayList<>();
        for (EnumItemPo po : request.getList()) {
            if (distinctList.contains(po.itemName)) {
                throw new RuntimeException(ResultCode.EnumItemExists.getCode().toString());
            } else {
                distinctId = po.getEnumID();
                distinctList.add(po.itemName);
            }
        }
        //数据库名字排重
        List<String> checkName = enumItemDao.batchGetByNameAndEnum(distinctId, distinctList);
        if (checkName.size() > 0) {
            String msg = StringUtils.join(checkName, "、");
            Throwable throwable = new Throwable(msg + ResultCode.EnumItemExists.getMessage());
            throw new RuntimeException(ResultCode.EnumItemExists.getCode().toString(), throwable);
        }


        Boolean result = enumItemDao.batchInsert(request.getList());
        EnumItemPo enumInDb = enumItemDao.getById(distinctId);
        List<String> operationContentList = new ArrayList<>();
        for (EnumItemPo po : request.getList()) {
            operationContentList.add(String.format("%s新增%s。", enumInDb.getEnumDescription(), po.getItemName()));
        }
        operationLogService.batchInsert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.EstateBasicInfo,
                OpertionTypeEnum.Add, operationContentList);
        return true;
    }

    /**
     * 批量修改、删除枚举项
     */
    public Integer batchDeleteAndUpdateEnumItem(BatchDeleteAndUpdateEnumItemRequest request) {
        return 0;
    }

    /**
     * 枚举项搜索
     */
    public List<EnumItemPo> searchEnumItem(SearchEnumItemRequest request) {
        return new ArrayList<>();
    }

    /**
     * 检查枚举项名字是否存在
     */
    public Boolean checkEnumItemName(CheckEnumItemNameRequest request) {
        return false;
    }

    /**
     * 枚举项关联关系搜索
     */
    public List<EnumItemRelationPo> searchEnumItemRelationByCriteria(SearchEnumItemRelationByCriteriaRequest request) {
        return new ArrayList<>();
    }

    /**
     * 枚举项关联关系修改
     */
    public Integer updateEnumItemRelationList(UpdateEnumItemRelationListRequest request) {
        return 0;
    }
}
