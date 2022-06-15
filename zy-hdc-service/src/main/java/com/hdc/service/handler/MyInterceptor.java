package com.hdc.service.handler;

import com.centaline.aplus.common.model.LoginUser;
import com.hdc.config.JwtInitProperties;
import com.hdc.entity.dto.ResultCode;
import com.hdc.entity.dto.request.third.A_AddHouseRequest;
import com.hdc.entity.dto.request.third.A_HouseTypeImgReguest;
import com.hdc.entity.dto.request.third.A_UpdateHouseRequest;
import com.hdc.entity.po.baseInfo.AuthorizedUserPo;
import com.hdc.service.config.ServiceAppConfig;
import com.hdc.utils.ConstantUtils;
import com.hdc.utils.JwtAService;
import com.hdc.utils.JwtUtils;
import com.hdc.utils.SHA256Utils;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Configuration
@ToString
@Slf4j
public   class MyInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtInitProperties properties;
//    private static final String authKey = "Authorization";
//    private static final String authReplaceKey = "Basic ";
    @Autowired
    private ServiceAppConfig serviceAppConfig;
    @Autowired
    private JwtAService jwtAService;
   //无需验证URL
   private static List<String> returnUrl = Arrays.asList("/authorizeduser/login");

//    //无需验证URL
//    private static List<String> returnUrl = Arrays.asList("/authorizeduser/login",
//            "/json/reply/a_addhouserequest",
//            "/json/reply/a_deletehouserequest",
//            "/json/reply/a_lockhouserequest",
//            "/json/reply/a_housetypeimgreguest");


    /**
     * 在请求处理之前进行调用（Controller方法调用之前
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse httpServletResponse, Object o) throws Exception {
        //无需验证URL
        for (String str : returnUrl) {
            if (request.getRequestURI().toLowerCase(Locale.ROOT).contains(str)) {
                return true;
            }
        }
        //第三方认证
//        HandlerMethod handlerMethod = (HandlerMethod) o;
//        BasicAuthorizationCheck permission = findBasicAuthorizationCheck(handlerMethod);
//        if (permission != null && !StringUtils.isEmpty(permission.value())) {
//            String authorization = request.getHeader(authKey);
//            if (StringUtils.isEmpty(authorization)) {
//                return false;
//            }
//
//            String plainCreds = String.format("%s:%s", serviceAppConfig.THIRD_AUTH_USERNAME, serviceAppConfig.THIRD_AUTH_PASSWORD);
//            byte[] plainCredsBytes = plainCreds.getBytes();
//            byte[] base64CredsBytes = Base64.encodeBase64(plainCredsBytes);
//            String base64Creds = new String(base64CredsBytes);
//            return authorization.replace(authReplaceKey,"").equals(base64Creds);
//        }

        //A+验证
        String atoken = request.getHeader(ConstantUtils.A_TOKEN);
        if(!StringUtils.isEmpty(atoken) && atoken.startsWith(properties.A_JWT_TOKEN_PREFIX)) {
            log.info("A+ token:" + atoken);
            return true;
        }
        //第三方认证
        String thirdToken = request.getHeader(ConstantUtils.HDC_TOKEN);
        String thirdTime_Stamp = request.getHeader(ConstantUtils.HDC_TOKEN_TIME_STAMP);
        String thirdToken_Key = request.getHeader(ConstantUtils.HDC_TOKEN_KEY);
        if (!StringUtils.isEmpty(thirdToken) && !StringUtils.isEmpty(thirdTime_Stamp) && !StringUtils.isEmpty(thirdToken_Key)) {

            Long startTime = Long.parseLong(thirdTime_Stamp);
            Long endTime = System.currentTimeMillis();    //获取毫秒数
            Long timeDifference = endTime - startTime;
            Long second = timeDifference / 1000;  //计算秒
            if (second > 60 * 3) {
                //验证三分钟
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
            if (thirdToken_Key.equals(serviceAppConfig.THIRD_AUTH_PUBLIC_KEY)) {
                String authStr = SHA256Utils.getSHA256(serviceAppConfig.THIRD_AUTH_PRIVATE_KEY + "_" + thirdTime_Stamp);
                if (!authStr.equals(thirdToken)) {
                    throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
                }else {
                    return true;
                }
            }
        }
        //本项目验证
        String token = request.getHeader(ConstantUtils.WEB_TOKEN);
        String cityid = request.getHeader(ConstantUtils.CITYID);
        if (StringUtils.isEmpty(token)) {
            token = request.getParameter(ConstantUtils.WEB_TOKEN);
            cityid = request.getParameter(ConstantUtils.CITYID);
        }
        if (StringUtils.isEmpty(token)) {
            throw new RuntimeException(ResultCode.TokenIsNull.getCode().toString());
        }
        if (StringUtils.isEmpty(cityid)) {
            throw new RuntimeException(ResultCode.CityIsNull.getCode().toString());
        }
        try {
            AuthorizedUserPo infoFromToken = JwtUtils.getInfoFromToken(token, properties.getPublicKey());
            if (infoFromToken == null) {
                throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
            }
        } catch (Exception ex) {
            throw new RuntimeException(ResultCode.Unauthorized.getCode().toString());
        }
        return true;

    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {

    }


    private BasicAuthorizationCheck findBasicAuthorizationCheck(HandlerMethod handlerMethod) {
        // 在方法上寻找注解
        // 判断这个方法是否被注解注释了
        return handlerMethod.getMethodAnnotation(BasicAuthorizationCheck.class);
    }
}