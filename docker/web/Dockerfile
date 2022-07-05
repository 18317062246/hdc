FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD zy-hdc-site-web/target/zy-hdc-site-web-${jar-version}-SNAPSHOT.jar zy-hdc-site-web.jar
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV APOLLO_META ""
ENV appPort 0
ENV appId ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Djava.security.egd=file:/dev/./urandom -jar /zy-hdc-site-web.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${appId} --server.port=${appPort}"]
