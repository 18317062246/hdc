FROM openjdk:8
ENV TZ=Asia/Shanghai
ARG SONAR
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
RUN if [ "$SONAR" = "true" ];then echo 'sonar'&&mvn clean verify -Dmaven.test.skip=true sonar:sonar -Dsonar.host.url=http://sonar.centaline.com.cn -Dsonar.projectName=Centa.Hdc-Web.java -Dsonar.login=578f767e11a64bca2a404b6b3aa38b33e336e968;fi

ADD zy-hdc-site-web/target/zy-hdc-site-web-0.0.2-SNAPSHOT.jar zy-hdc-site-web.jar
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV APOLLO_META ""
ENV appPort 0
ENV appId ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Djava.security.egd=file:/dev/./urandom -jar /zy-hdc-site-web.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${appId} --server.port=${appPort}"]
