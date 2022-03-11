package com.hdc.service.dao.estate;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.po.building.*;
import com.hdc.entity.po.criteria.BuildingByEstatePeerCompanyCriteria;
import com.hdc.entity.po.criteria.BuildingCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.BuildingMapper;
import com.hdc.service.mapper.BuildingUplinkInfoMapper;
import com.hdc.utils.HdcStringUtils;
import org.checkerframework.checker.units.qual.A;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@DS("hdc")
public class BuildingDao implements IBaseDao<BuildingPo, Long> {
    @Resource
    private BuildingMapper buildingMapper;
    @Resource
    private AuthUserUtils authUserUtils;
    @Resource
    private BuildingUplinkInfoMapper buildingUplinkInfoMapper;


    @Override
    public BuildingPo insert(BuildingPo t) {
        t.setCreateTime(new Date());
        t.setCreateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setCreateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        try {
            t.setBuildingNameFirstPY(HdcStringUtils.getFirstPinyin(t.getBuildingName()));
            t.setCertNameFirstPY(HdcStringUtils.getFirstPinyin(t.getCertName()));
            t.setBuildingNameFullPY(HdcStringUtils.getPinyin(t.getBuildingName()));
        } catch (Exception EX) {

        }
        Long id = buildingMapper.insert(t);
        t.setBuildingID(id);
        if (t.getUplinkInfo() != null) {
            t.setBuildingID(id);
            buildingUplinkInfoMapper.insert(t.getUplinkInfo());
        }
        return t;
    }

    @Override
    public Integer markForDelete(Long aLong) {
        return null;
    }

    @Override
    public Integer updateById(BuildingPo t) {
        t.setUpdateUserName(authUserUtils.getCurrentUserInfo().getUserName());
        t.setUpdateUserNo(authUserUtils.getCurrentUserInfo().getUserNo());
        t.setUpdateTime(new Date());
        try{
            t.setBuildingNameFirstPY(HdcStringUtils.getFirstPinyin(t.getBuildingName()));
            t.setCertNameFirstPY(HdcStringUtils.getFirstPinyin(t.getCertName()));
            t.setBuildingNameFullPY(HdcStringUtils.getPinyin(t.getBuildingName()));
        }catch (Exception EX){

        }
        if (t.getUplinkInfo() != null) {
            t.setBuildingID(t.getBuildingID());
            if(buildingUplinkInfoMapper.getCountByBuildingId(t.getBuildingID())>0){
                buildingUplinkInfoMapper.updateById(t.getUplinkInfo());
            }else{
                buildingUplinkInfoMapper.insert(t.getUplinkInfo());
            }
            buildingUplinkInfoMapper.insert(t.getUplinkInfo());
        }
        return buildingMapper.updateById(t);
    }

    @Override
    public BuildingPo getById(Long buildingId) {
        return buildingMapper.getById(buildingId);
    }


    /**
     * 栋座列表分页查询
     */
    public PageInfo<BuildingPo> searchByCriteria(BuildingCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<BuildingPo> resultList = buildingMapper.searchByCriteria(search);
        PageInfo<BuildingPo> pageResult = new PageInfo<BuildingPo>(resultList);
        return pageResult;
    }

    /**
     * 根据栋座名称和楼盘id查询栋座信息
     */
    public List<BuildingPo> searchBuildingByEstateId(BuildingCriteria search) {
        List<BuildingPo> resultList = buildingMapper.searchBuildingByEstateId(search);
        return resultList;
    }

    /**
     * 判断栋座是否存在
     */
    public Integer existsBuilding(Integer estateId, String buildingName) {
        return buildingMapper.existsBuilding(estateId, buildingName);
    }

    /**
     * 删除栋座
     */
    public Integer deleteBuilding(List<Long> list) {
        return buildingMapper.deleteBuilding(list, authUserUtils.getCurrentUserInfo().getUserName(), authUserUtils.getCurrentUserInfo().getUserNo());
    }

    /**
     * Estate  House
     */
    public Long getPrimaryId(String idType) {
        return buildingMapper.getBuildingId(idType);
    }

    /**
     * 批量添加栋座
     */
    @Transactional
    public Boolean batchInsertBuilding(List<BuildingPo> list) {
        for (BuildingPo po : list) {
            insert(po);
        }
        return true;
    }

    /**
     * 批量生成栋座
     */
    public List<Long> batchGenerateBuilding(GenerateBuildingPo generateBuildingPo) {
        return buildingMapper.batchGenerateBuilding(generateBuildingPo);
    }

    /**
     * 批量转移栋座
     */
    public Integer batchTransferBuilding(List<Long> buildingIds, Integer originEstateId, Integer targetEstateId) {
        return buildingMapper.batchTransferBuilding(buildingIds, originEstateId, targetEstateId);
    }

    /**
     * 批量合并栋座
     */
    public Integer batchMergeBuilding(List<Long> originBuildingIds, List<Long> targetBuildingIds, Integer originEstateId, Integer targetEstateId) {
        List<MergeBuildingItem> list = new ArrayList<>();
        for (int i = 0; i < originBuildingIds.size(); i++) {
            MergeBuildingItem item = new MergeBuildingItem();
            item.setOriginBuildingId(originBuildingIds.get(i));
            item.setTargetBuildingID(targetBuildingIds.get(i));
            item.setTargetEstateID(targetEstateId);
            list.add(item);
        }
        MergeBuilding mergeBuilding = new MergeBuilding();
        mergeBuilding.setMergeBuildingList(list);
        mergeBuilding.setOriginBuildingIds(originBuildingIds);
        mergeBuilding.setTargetEstateId(targetEstateId);
        mergeBuilding.setOriginEstateId(originEstateId);
        return buildingMapper.batchMergeBuilding(mergeBuilding);
    }

    /**
     * 批量锁定/解锁
     */
    public Integer batchSetLockBuilding(BatchLockBuildingPo po) {
        return buildingMapper.batchSetLockBuilding(po);
    }

    /**
     * 根据keyid获取buildingid
     */
    public ORMBuildingID getOrmBuildingId(UUID uuid) {
        return buildingMapper.getOrmBuildingId(uuid);
    }

    /**
     * 根据buildingid获取keyid
     */
    public ORMBuildingID getOrmBuildingIdById(Long buildingId) {
        return buildingMapper.getORMBuildingIDById(buildingId);
    }

    /**
     * 批量刷新栋座继承
     */
    public Integer batchIsInheritUpdate(IsInheritUpdateBuildingPo po) {
        return buildingMapper.batchIsInheritUpdate(po);
    }

    /**
     * 栋座端口映射
     */
    public List<BuildingPeerCompanyEstatePo> getPeerCompanyByBuildingId(Long buildingId) {
        return buildingMapper.getPeerCompanyByBuildingId(buildingId);
    }

    /**
     * 获取和楼盘端口一致的栋座
     */
    public PageInfo<BuildingPo> searchBuildingByEstatePeerCompany(BuildingByEstatePeerCompanyCriteria criteria) {
        PageHelper.startPage(criteria.getPageIndex(), criteria.getPageSize());
        List<BuildingPo> resultList = buildingMapper.searchBuildingByEstatePeerCompany(criteria);
        PageInfo<BuildingPo> pageResult = new PageInfo<BuildingPo>(resultList);
        return pageResult;
    }

    /**
     * 批量更新竣工年份
     */
    public Integer updateCompleteYearByBuildingIds(List<Long> ids, Date completeYear) {
        return buildingMapper.updateCompleteYearByBuildingIds(ids, completeYear);
    }

    /**
     * 根据BuildingId拿学校
     */
    public List<BuildingSchoolPo> getEstateSchoolByBuildingId(Long buildingId) {
        return buildingMapper.getEstateSchoolByBuildingId(buildingId);
    }

    /**
     * 根据estateId拿学校
     */
    public List<BuildingSchoolPo> getBuildingSchoolByEstateId(Integer estateId) {
        return buildingMapper.getBuildingSchoolByEstateId(estateId);
    }

    /**
     * 批量修改栋座学校关联
     */
    @Transactional
    public Boolean batchUpdateBuildingSchool(List<Long> buildingIds, List<Integer> schoolIds) {
        if (schoolIds == null || schoolIds.size() == 0 || buildingIds == null || buildingIds.size() == 0) {
            return false;
        }
        List<Integer> schoolParam = schoolIds.stream().filter(x -> x > 0).collect(Collectors.toList());
        List<Long> buildingParm = buildingIds.stream().filter(x -> x > 0).collect(Collectors.toList());

        if (schoolParam.size() == 0 || buildingParm.size() == 0) {
            return false;
        }
        List<BuildingSchoolPo> schools = new ArrayList<>();
        buildingParm.forEach((x) -> {
            schoolParam.forEach((y) -> {
                BuildingSchoolPo school = new BuildingSchoolPo();
                school.setSchoolID(y);
                school.setBuildingID(x);
                school.setUpdateTime(new Date());
                schools.add(school);
            });
        });

        buildingMapper.deleteBatchUpdateBuildingSchool(buildingParm);
        buildingMapper.insertBatchUpdateBuildingSchool(schools);
        return true;
    }

}
