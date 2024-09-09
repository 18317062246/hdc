FROM harbor.centaline.com.cn/library/java:8-alpine
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD hdc-service-1.0.2-SNAPSHOT.jar hdc-service.jar

ENV APP_ID ""
ENV APOLLO_META ""
ENV APOLLO_SECRET ""
ENV APP_PORT 0
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV DUBBO_PORT 0
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Dapollo.meta=${APOLLO_META} -Dapollo.accesskey.secret=${APOLLO_SECRET} -Dapollo.bootstrap.enabled=true -Dapp.id=${APP_ID}  -Djava.security.egd=file:/dev/./urandom -jar /hdc-service.jar  --server.port=${APP_PORT} --dubbo.protocol.port=${DUBBO_PORT}"]
