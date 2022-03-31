package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.request.store.CheckStoreNameRequest;
import com.hdc.entity.dto.request.store.DeleteStoreRequest;
import com.hdc.entity.po.baseInfo.RecycleBinPo;
import com.hdc.entity.po.baseInfo.StorePo;
import com.hdc.entity.po.criteria.RecycleBinCriteria;
import com.hdc.entity.po.criteria.StoreCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.RecycleBinMapper;
import com.hdc.service.mapper.StoreMapper;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author wbfancy
 * @version 1.0
 * @description: TODO
 * @date 2022/3/8 11:14
 */
@Component
@DS("hdc")
public class RecycleBinDao {
    @Resource
    private RecycleBinMapper recycleBinMapper;

    /**
     *回收站列表
     */
    public PageInfo<RecycleBinPo> searchByCriteria(RecycleBinCriteria request) {
        PageHelper.startPage(request.getPageIndex(), request.getPageSize());
        List<RecycleBinPo> resultList = recycleBinMapper.searchByCriteria(request);
        PageInfo<RecycleBinPo> pageResult = new PageInfo<RecycleBinPo>(resultList);
        pageResult.setTotal(resultList.size());
        return pageResult;
    }
    /**
     *批量删除回收站
     */
    public Integer batchDeleteHouse(List<Long> houseIdList) {
        return recycleBinMapper.batchDeleteHouse(houseIdList);
    }

    /**
     * 新增房间是否存在回收站
     */
    public Integer batchRestoreHouse(List<Long> houseIdList) {
        return recycleBinMapper.batchRestoreHouse(houseIdList);
    }

    /**
     * 新增房间是否存在回收站
     */
    public Boolean isHouseExitsRecycle(Long buildingId, List<String> roomNos) {
        List<RecycleBinPo> recycleBins = recycleBinMapper.isHouseExitsRecycle(buildingId, roomNos);
        return CollectionUtils.isEmpty(recycleBins);
    }
}
