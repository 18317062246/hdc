package com.hdc.test.junittest;

import com.hdc.apidubbo.dto.request.HdcHouseTypeImgReguest;
import com.hdc.apidubbo.dto.response.HdcApiDataResult;
import com.hdc.apidubbo.dto.response.HdcHouseTypeImgThirdResponse;
import com.hdc.apidubbo.entity.Constants;
import com.hdc.apidubbo.impl.IHdcDubboService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.junit.Test;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * 需要  传递token 所以改成Controller 参数在 DubboArgsFilter
 * */
@Controller
@RequestMapping("/APlus")
public class APlusController {
    @DubboReference(interfaceClass = IHdcDubboService.class, registry = Constants.DUBBO_HDC)
    private IHdcDubboService iHdcDubboService;


    @RequestMapping("/houseTypeImg")
    public void houseTypeImg() {
        HdcHouseTypeImgReguest reguest = new HdcHouseTypeImgReguest();
        reguest.setEstateKeyId("F6D943A8-5150-C798-76E7-08D4C509EEA1");
        HdcApiDataResult<List<HdcHouseTypeImgThirdResponse>> result = iHdcDubboService.houseTypeImg(reguest);

        System.out.println("返回结果：" + result.getResultNo() + result.getResult());
    }
}