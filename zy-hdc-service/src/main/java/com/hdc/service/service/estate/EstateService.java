package com.hdc.service.service.estate;

import com.github.pagehelper.PageInfo;
import com.hdc.entity.dto.request.estate.*;
import com.hdc.entity.dto.request.file.ImportEstateReguest;
import com.hdc.entity.dto.response.clean.ImportEstateResult;
import com.hdc.entity.po.estate.EstatePo;
import com.hdc.entity.po.estate.EstateImgPo;
import com.hdc.entity.po.estate.EstateTypeImgPo;
import com.hdc.entity.po.estate.EstateMappingPlusIDPo;
import com.hdc.entity.po.estate.EstateSchoolPo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 楼盘服务
 * */
@Service
public class EstateService {

    /**
     * 楼盘列表分页查询
     */
    public PageInfo<EstatePo> searchEstate(SearchEstateRequest request) {
        return null;
    }

    /**
     * 添加楼盘
     */
    public Integer addEstate(AddEstateRequest request) {
        return 0;
    }

    /**
     * 修改楼盘信息
     */
    public Integer editEstate(EditEstateRequest request) {
        return 0;
    }


    /**
     * 根据楼盘id 获取楼盘信息
     */
    public EstatePo getEstateById(GetEstateByIdRequest request) {
        return null;
    }

    /**
     * 批量转移楼盘区域
     */
    public Integer transferEstate(TransferEstateRequest request) {
        return 0;
    }

    /**
     * 判断楼盘是否存在 存在true  不存在false
     */
    public boolean existsEstate(ExistsEstateRequest request) {
        return false;
    }

    /**
     * 根据线路id和站点id获取楼盘id
     */
    public List<Integer> estateLine(EstateLineRequest request) {
        return null;
    }

    /**
     * 删除楼盘
     */
    public boolean deleteEstate(DeleteEstateRequest request) {
        return false;
    }

    /**
     * 批量添加小区 栋座图片
     */
    public boolean addEstateImg(AddEstateImgRequest request) {
        return false;
    }

    /**
     * 替换现有户型图 图片
     */
    public boolean addHouseTypeImg(AddHouseTypeImgRequest request) {
        return false;
    }

    /**
     * 添加户型图 图片
     */
    public boolean addSingleHouseTypeImg(AddSingleHouseTypeImgRequest request) {
        return false;
    }

    /**
     * 根据楼盘id获取小区图 栋座图
     */
    public List<EstateImgPo> getEstateImg(GetEstateImgReguest request) {
        return null;
    }

    /**
     * 根据楼盘id获取户型图
     */
    public List<EstateTypeImgPo> getHouseTypeImg(GetHouseTypeImgReguest request) {
        return null;
    }

    /**
     * 根据EstaeKeyId 获取estateid
     */
    public EstateMappingPlusIDPo estateKeyId(EstateKeyIdRequest request) {
        return null;
    }

    public boolean setEstatePublicState(SetEstatePublicStateRequest request) {
        return false;
    }

    public boolean setMarketLevelToThreeByEstateId(SetMarketLevelToThreeByEstateIdRequest request) {
        return false;
    }


    public boolean checkImportEstate(CheckImportEstateReguest request) {
        return false;
    }

    /**
     * 导入楼盘 ImportEstate
     */
    public ImportEstateResult importEstate(ImportEstateReguest request) {
        return null;
    }

    /**
     * 根据小区ID获取学校列表
     */
    public List<EstateSchoolPo> getEstatSchoolByEstateId(GetEstatSchoolByEstateIdRequest request) {
        return null;
    }
}
