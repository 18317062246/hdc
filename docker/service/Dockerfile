FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD hdc-service-1.0.0-SNAPSHOT.jar hdc-service.jar
ADD logback-spring.xml logback-spring.xml


ENV APP_ID ""
ENV APOLLO_META ""
ENV APOLLO_SECRET ""
ENV APP_PORT 0
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV APPLICATIONNAME ""
ENV AGENTID ""
ENV DUBBO_PORT 0
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Dapollo.meta=${APOLLO_META} -Dapollo.accesskey.secret=${APOLLO_SECRET} -Dapollo.bootstrap.enabled=true -Dapp.id=${APP_ID} -Dpinpoint.applicationName=${APPLICATIONNAME} -Dpinpoint.container -Dpinpoint.agentId=${AGENTID} -Djava.security.egd=file:/dev/./urandom -jar /hdc-service.jar  --server.port=${APP_PORT} --dubbo.protocol.port=${DUBBO_PORT}  logging.config=/logback-spring.xml"]
