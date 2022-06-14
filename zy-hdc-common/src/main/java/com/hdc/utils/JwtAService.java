package com.hdc.utils;

import com.centaline.aplus.common.model.LoginUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Jwt服务类
 * @author xingyk
 */
@Service
@Slf4j
public class JwtAService {
    private static final String CLAIM_KEY_ROLE_ID = "roleId";
    private static final String CLAIM_KEY_ROLE_NAME = "roleName";
    private static final String CLAIM_KEY_EMPLOYEE_NO = "employeeNo";
    private static final String CLAIM_KEY_EMPLOYEE_NAME = "employeeName";
    private static final String CLAIM_KEY_DEPARTMENT_ID = "departmentId";
    private static final String CLAIM_KEY_DEPARTMENT_NO = "departmentNo";
    private static final String CLAIM_KEY_DEPARTMENT_NAME = "departmentName";
    private static final String CLAIM_KEY_CORPORATION_ID = "corporationId";
    private static final String CLAIM_KEY_CITY_ID = "cityId";
    @Value("${ajwt.secret}")
    private String secret;


    /**
     * 获取token中的用户信息
     *
     * @param token
     * @return
     */
    public LoginUser getUserFromToken(String token) {
        LoginUser identity = null;
        try {
            final Claims claims = getClaimsFromToken(token);
            if (claims != null) {
                String userId = claims.getSubject();
                String roleId = claims.get(CLAIM_KEY_ROLE_ID).toString();
                String roleName = claims.get(CLAIM_KEY_ROLE_NAME).toString();
                String employeeNo = claims.get(CLAIM_KEY_EMPLOYEE_NO).toString();
                String employeeName = claims.get(CLAIM_KEY_EMPLOYEE_NAME).toString();
                String departmentId = claims.get(CLAIM_KEY_DEPARTMENT_ID).toString();
                String departmentName = claims.get(CLAIM_KEY_DEPARTMENT_NAME).toString();
                String corporationId = claims.get(CLAIM_KEY_CORPORATION_ID).toString();
                String cityId = claims.get(CLAIM_KEY_CITY_ID).toString();
                String departmentNo = claims.get(CLAIM_KEY_DEPARTMENT_NO).toString();

                identity = new LoginUser(userId, employeeNo, employeeName, roleId, roleName, departmentId, departmentName, departmentNo,corporationId, cityId);
            }
        } catch (Exception e) {
            identity = null;
        }
        return identity;
    }

    /**
     * 从token中取出jwt的负载信息
     *
     * @param
     * @return
     * @author xingyk@centaline.com.cn
     * @date 2021/12/31 10:03
     */
    private Claims getClaimsFromToken(String token) {
        Claims claims;
        try {
            claims = Jwts.parser()
                    .setSigningKey(secret)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            claims = null;
            log.info("JWT格式验证失败{}", token);
        }
        return claims;
    }

}
