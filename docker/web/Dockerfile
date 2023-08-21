FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD hdc-site-web-0.0.2-SNAPSHOT.jar hdc-site-web.jar
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV APOLLO_META ""
ENV APP_PORT 0
ENV APP_ID ""
ENV APOLLO_SECRET ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Dapollo.configService=${APOLLO_META} -Dapollo.accesskey.secret=${APOLLO_SECRET} -Djava.security.egd=file:/dev/./urandom -jar /hdc-site-web.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${APP_ID} --server.port=${APP_PORT}"]
