package com.hdc.config;

import com.hdc.utils.RsaUtils;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Configuration;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.text.SimpleDateFormat;
import java.util.Date;

@Data
@Configuration
public class JwtInitProperties {
    @Value("${hdc.jwt.secret}")
    private String secret;
    @Value("${hdc.jwt.expire}")
    private Integer expire;
    //版本号
    private String version;

    @Value("${ajwt.secret}")
    public String A_JWT_SECRET;
    /**
     * A+ token 前缀
     */
    @Value("${ajwt.token-prefix}")
    public String A_JWT_TOKEN_PREFIX;
    /**
     * A+ token 前缀
     */
    @Value("${ajwt.token-prefix-replace}")
    public String A_JWT_TOKEN_PREFIX_REPLACE;

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public Integer getExpire() {
        return expire;
    }

    public void setExpire(Integer expire) {
        this.expire = expire;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}