FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD hdc-site-web-1.0.0-SNAPSHOT.jar hdc-site-web.jar
ADD logback-spring.xml logback-spring.xml

ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV APOLLO_META ""
ENV APP_PORT 0
ENV APP_ID ""
ENV APOLLO_SECRET ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS  -Dapollo.meta=${APOLLO_META} -Dapollo.bootstrap.enabled=true -Dapp.id=${APP_ID} -Dapollo.accesskey.secret=${APOLLO_SECRET} -Djava.security.egd=file:/dev/./urandom -jar /hdc-site-web.jar --server.port=${APP_PORT} --logging.config=/logback-spring.xml"]
