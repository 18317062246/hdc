package com.hdc.service.dao.baseInfo;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.entity.po.baseInfo.ShopDistrictPo;
import com.hdc.entity.po.criteria.ShopDistrictCriteria;
import com.hdc.service.impl.IBaseDao;
import com.hdc.service.mapper.ShopDistrictMapper;
import com.hdc.service.utils.AuthUserUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Component
@DS("hdc")
public class ShopDistrictDao implements IBaseDao<ShopDistrictPo, Integer> {
    @Resource
    private ShopDistrictMapper shopDistrictMapper;
    @Resource
    private AuthUserUtils authUserUtils;

    @Override
    public ShopDistrictPo insert(ShopDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        Integer id = shopDistrictMapper.insert(t);
        t.setShopDistrictID(id);
        return t;
    }

    @Override
    public Integer markForDelete(Integer integer) {
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        return shopDistrictMapper.markForDelete(integer, authorizedUserPo.getUserNo(), authorizedUserPo.getUserName());
    }

    @Override
    public Integer updateById(ShopDistrictPo t) {
        t.setCreateTime(new Date());
        AuthorizedUserPo authorizedUserPo= authUserUtils.getCurrentUserInfo();
        t.setUpdateUserNo(authorizedUserPo.getUserNo());
        t.setUpdateUserName(authorizedUserPo.getUserName());
        t.setUpdateTime(new Date());
        return shopDistrictMapper.updateById(t);
    }

    @Override
    public ShopDistrictPo getById(Integer integer) {

        return shopDistrictMapper.getById(integer);
    }

    /**
     * 搜索片区
     */
    public List<ShopDistrictPo> searchByCriteria(ShopDistrictCriteria search) {
        return shopDistrictMapper.searchByCriteria(search);
    }

    /**
     * 搜索片区
     */
    public PageInfo<ShopDistrictPo> searchByCriteriaForPage(ShopDistrictCriteria search) {
        PageHelper.startPage(search.getPageIndex(), search.getPageSize());
        List<ShopDistrictPo> resultList = shopDistrictMapper.searchByCriteria(search);
        PageInfo<ShopDistrictPo> pageResult = new PageInfo<ShopDistrictPo>(resultList);
        return pageResult;
    }



    /**
     * 检查能否删除
     */
    public Integer checkDelete(Integer id) {
        return shopDistrictMapper.checkDelete(id);
    }

    /**
     * 检查能否添加
     */
    public Integer checkName(String name, Integer id) {
        return shopDistrictMapper.checkName(name, id);
    }
}
