FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD zy-hdc-service-0.0.1.jar zy-hdc-service.jar
ENV profile=""
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV appid="zy-hdc-service"
EXPOSE 8036
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Djava.security.egd=file:/dev/./urandom -jar /zy-hdc-service.jar --spring.profiles.active=${profile}"]