package com.hdc.config;

import com.hdc.utils.RsaUtils;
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
public class JwtInitProperties implements ApplicationRunner {
    // 公钥
    private PublicKey publicKey;
    // 私钥
    private PrivateKey privateKey;
    @Autowired
    private AutowireCapableBeanFactory beanFactory;
    @Value("${hdc.jwt.publicFilePath}")
    private String publicFilePath;
    @Value("${hdc.jwt.privateFilePath}")
    private String privateFilePath;
    @Value("${hdc.jwt.privateFileCreate}")
    private boolean privateFileCreate;
    @Value("${hdc.jwt.secret}")
    private String secret;
    @Value("${hdc.jwt.expire}")
    private Integer expire;
    //版本号
    private String version;
    @Autowired
    private DefaultListableBeanFactory defaultListableBeanFactory;

    /**
     * A+ token 前缀
     * */
    @Value("${ajwt.token-prefix}")
    public String A_JWT_TOKEN_PREFIX;

    /**
     * 项目启动后创建bean
     *
     * @param args
     * @throws Exception
     */
    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(privateFileCreate) {
            RsaUtils.generateKey(publicFilePath, privateFilePath, secret);
        }
        this.publicKey = RsaUtils.getPublicKey(publicFilePath);
        this.privateKey = RsaUtils.getPrivateKey(privateFilePath);
        SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
        String createTime = df.format(new Date());
        this.version = "v" + createTime;
        defaultListableBeanFactory.registerSingleton("version", version);
        defaultListableBeanFactory.registerSingleton("publicKey", publicKey);
        defaultListableBeanFactory.registerSingleton("privateKey", privateKey);
        beanFactory.autowireBean(version);
        beanFactory.autowireBean(publicKey);
        beanFactory.autowireBean(privateKey);
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(PublicKey publicKey) {
        this.publicKey = publicKey;
    }

    public PrivateKey getPrivateKey() {
        return privateKey;
    }

    public void setPrivateKey(PrivateKey privateKey) {
        this.privateKey = privateKey;
    }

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

