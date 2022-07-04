package com.hdc.service.service.baseInfo;

import com.hdc.service.dao.baseInfo.ThirdBusinessDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 第三方业务相关服务
 * */
@Service
public class ThirdBusinessService {
    @Autowired
    private ThirdBusinessDao thirdBusinessDao;
    /**
     * 获取安居客Token
     */
    public String getAnjukeToken() {
        return thirdBusinessDao.getAnjukeToken();
    }
}
