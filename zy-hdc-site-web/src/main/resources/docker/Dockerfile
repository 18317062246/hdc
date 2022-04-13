FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD zy-hdc-site-web-0.0.1-SNAPSHOT.jar zy-hdc-site-web.jar
ENV profile=""
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV appid="zy-hdc-site-web"
EXPOSE 8038
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Djava.security.egd=file:/dev/./urandom -jar /zy-hdc-site-web.jar --spring.profiles.active=${profile}"]