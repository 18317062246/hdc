FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD zy-hdc-service/target/zy-hdc-service-${jar-version}.jar zy-hdc-service.jar
ENV appId ""
ENV APOLLO_META ""
ENV appPort 0
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Djava.security.egd=file:/dev/./urandom -jar /zy-hdc-service.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${appId} --server.port=${appPort}"]
