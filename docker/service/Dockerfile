FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD hdc-service-0.0.2.jar hdc-service.jar
ARG INSTALL_URL=https://static.centanet.com/pinpoint/pinpoint-agent-2.0.3.tar.gz

ENV SAMPLING_RATE 1
RUN curl -SL ${INSTALL_URL} -o pinpoint-agent.tar.gz \
        && gunzip pinpoint-agent.tar.gz \
        && mkdir pinpoint-agent \
        && tar -xf pinpoint-agent.tar --strip 1 -C /pinpoint-agent \
        && rm pinpoint-agent.tar \
        && sed -i 's/profiler.transport.grpc.collector.ip=127.0.0.1/profiler.transport.grpc.collector.ip=10.69.1.126/g' /pinpoint-agent/profiles/release/pinpoint-env.config \
        && sed -i 's/profiler.collector.ip=127.0.0.1/profiler.collector.ip=10.69.1.126/g' /pinpoint-agent/profiles/release/pinpoint-env.config \
        && sed -i 's/profiler.sampling.rate=20/profiler.sampling.rate=${SAMPLING_RATE}/g' /pinpoint-agent/profiles/release/pinpoint-env.config


ENV APP_ID ""
ENV APOLLO_META ""
ENV APOLLO_SECRET ""
ENV APP_PORT 0
ENV JAVA_OPTS ""
ENV JMX_OPTS ""
ENV APPLICATIONNAME ""
ENV AGENTID ""
ENV DUBBO_PORT 0
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Dapollo.configService=${APOLLO_META} -Dapollo.accesskey.secret=${APOLLO_SECRET} -Dpinpoint.applicationName=${APPLICATIONNAME} -Dpinpoint.container -Dpinpoint.agentId=${AGENTID} -Djava.security.egd=file:/dev/./urandom -jar /hdc-service.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${APP_ID} --server.port=${APP_PORT} --dubbo.protocol.port=${DUBBO_PORT}"]
