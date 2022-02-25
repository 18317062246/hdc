package com.hdc.service.service.BaseInfo;

import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.BusinessZone.*;
import com.hdc.entity.po.BaseInfo.BusinessZonePo;
import com.hdc.entity.po.Criteria.BusinessZoneCriteria;
import com.hdc.entity.po.OperationLog.Enum.FunctionModuleEnum;
import com.hdc.entity.po.OperationLog.Enum.OperationItemEnum;
import com.hdc.entity.po.OperationLog.Enum.OpertionTypeEnum;
import com.hdc.service.dao.BaseInfo.BusinessZoneDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 地理片区Service
 * */
@Service
public class BusinessZoneService {
    @Autowired
    private BusinessZoneDao businessZoneDao;
    @Autowired
    private OperationLogService operationLogService;
    @Resource
    private AuthUserUtils authUserUtils;

    /**
     * 添加地理片区
     */
    public int addBusinessZone(AddBusinessZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        int checkName = businessZoneDao.getByCityAndBusinessZone( request.getModel().getZoneID(), request.getModel().getZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }

        BusinessZonePo result = businessZoneDao.insert(request.getModel());

        operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Zone, OpertionTypeEnum.Add, String.format("新增地理片区%s。", request.getModel().getZoneName()));

        return result.zoneID;
    }

    /**
     * 更新地理片区
     */
    public int updateBusinessZone(UpdateBusinessZoneRequest request) {
        if (request.getModel() == null || !StringUtils.isNotEmpty(request.getModel().getZoneName())) {
            throw new RuntimeException(ResultCode.ParameterVerificationFailed.getCode().toString());
        }
        BusinessZonePo businessZoneInDb = businessZoneDao.getById(request.getModel().getZoneID());
        if (businessZoneInDb == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        if (businessZoneInDb.getUpdateTime().after(request.getModel().getUpdateTime())) {
            throw new RuntimeException(ResultCode.BusinessZoneOutofDate.getCode().toString());
        }

        int checkName = businessZoneDao.getByCityAndBusinessZone(request.getModel().getZoneID(), request.getModel().getZoneName());
        if (checkName > 0) {
            throw new RuntimeException(ResultCode.BusinessZoneExists.getCode().toString());
        }

        int result = businessZoneDao.updateById(request.getModel());
        BusinessZonePo businessZone = businessZoneDao.getById(request.getModel().getZoneID());

        StringBuilder operationLogContent = new StringBuilder();
        if (businessZone.getZoneName() != businessZoneInDb.getZoneName()) {
            operationLogContent.append("地理片区名称由" + businessZoneInDb.getZoneName() + "变更为" + businessZone.getZoneName());
        }
        if (businessZone.getBusinessDistrictID() != businessZoneInDb.getBusinessDistrictID()) {
            operationLogContent.append("行政区由" + businessZoneInDb.getDistrictName() + "变更为" + businessZone.getDistrictName() + "。");
        }
        if (operationLogContent.toString().length() > 0) {
            operationLogService.insert(FunctionModuleEnum.DictionaryParam, OperationItemEnum.Zone, OpertionTypeEnum.Change, operationLogContent.toString());
        }
        return result;
    }


    /**
     * 搜索地理片区
     */
    public List<BusinessZonePo> searchBusinessZone(SearchBusinessZoneRequest request) {
        BusinessZoneCriteria criteria = new BusinessZoneCriteria();
        BeanUtils.copyProperties(request, criteria);
        return businessZoneDao.searchByCriteria(criteria);
    }

    /**
     * 根据城市id和片区id查询地理片区信息
     */
    public BusinessZonePo getBusinessZoneById(GetBusinessZoneByIdRequest request) {
        BusinessZonePo businessZone = businessZoneDao.getById(request.getZoneId());
        if (businessZone == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }
        return businessZone;
    }


    /**
     * 根据地理片区id删除地理片区信息
     */
    public int deleteBusinessZone(DeleteBusinessZoneRequest request) {
        BusinessZonePo businessZone = businessZoneDao.getById(request.getZoneId());
        if (businessZone == null) {
            throw new RuntimeException(ResultCode.BusinessZoneNotFound.getCode().toString());
        }

        List<String> checkDeleteList = businessZoneDao.checkDelete(businessZone.getZoneID());

        if (checkDeleteList != null && checkDeleteList.size() > 0) {
            String msg = StringUtils.join(checkDeleteList, "、");
            throw new RuntimeException(ResultCode.BusinessZoneNotDelete.getCode().toString());
        }
        Integer result = businessZoneDao.markForDelete(request.getZoneId());
        operationLogService.insert(FunctionModuleEnum.RecycleBin.DictionaryParam, OperationItemEnum.Zone, OpertionTypeEnum.Delete, String.format("删除地理片区%s。", businessZone.getZoneName()));

        return result;
    }

    /**
     * 检查地理片区名字是否存在
     */
    public boolean checkBusinessZoneName(CheckBusinessZoneNameRequest request) {
        int count = businessZoneDao.getByCityAndBusinessZone(request.getZoneId(), request.getZoneName());
        return count > 0;
    }
}