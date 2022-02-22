package com.hdc.web.controller;

import com.hdc.auth.AuthUserUtils;
import com.hdc.entity.dto.DataResult;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.vo.HeadView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class CommonController {

    @Autowired
    private AuthUserUtils authUserUtils;

    @RequestMapping("/common/getHead")
    @ResponseBody
    public DataResult<HeadView> GetHead() {
        HeadView view = new HeadView();
        try {
            view.loginUserName = authUserUtils.getCurrentUserInfo().getUserName();
            return DataResult.Success(view);
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Fail.getCode().toString());
        }
    }
}
