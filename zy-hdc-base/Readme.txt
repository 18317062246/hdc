http://localhost:8089/swagger-ui.html

全局约束
zy-hdc-base
        用于控制基本jar包版本信息
zy-hdc-common 公用类
        auth 用户信息
        config 配置信息
        rsa 加密相关
        utils 帮助类
zy-hdc-entity
        constants 静态变量
        dto.request 请求实体
        dto.response 响应实体
        po db交互对象（BO先不用）约定 首字母小写
        vo 页面交互对象
zy-hdc-service
        服务端
zy-hdc-site-wap
zy-hdc-site-web
        展示端
zy-hdc-sqlserver
        DB,封装部分功能，如sql语句打印等。

zy-hdc
用户登录 /AuthorizedUser/Login 返回token 存入cookie
zy-hdc-common
AuthUserUtils.getCurrentUserInfo 获取当前用户信息




