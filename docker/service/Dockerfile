FROM openjdk:8
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone
ADD zy-hdc-service/target/zy-hdc-service-0.0.2.jar zy-hdc-service.jar
ARG INSTALL_URL=https://static.centanet.com/pinpoint/pinpoint-agent-2.0.3.tar.gz

ENV SAMPLING_RATE 1
RUN curl -SL ${INSTALL_URL} -o pinpoint-agent.tar.gz \
        && gunzip pinpoint-agent.tar.gz \
        && mkdir pinpoint-agent \
        && tar -xf pinpoint-agent.tar --strip 1 -C /pinpoint-agent \
        && rm pinpoint-agent.tar \
        && sed -i 's/profiler.transport.grpc.collector.ip=127.0.0.1/profiler.transport.grpc.collector.ip=10.69.1.126/g' /pinpoint-agent/profiles/release/pinpoint.config \
        && sed -i 's/profiler.collector.ip=127.0.0.1/profiler.collector.ip=10.69.1.126/g' /pinpoint-agent/profiles/release/pinpoint.config \
        && sed -i 's/profiler.sampling.counting.sampling-rate=20/profiler.sampling.counting.sampling-rate=${SAMPLING_RATE}/g' /pinpoint-agent/profiles/release/pinpoint.config

ENV appId ""
ENV APOLLO_META ""
ENV appPort 0
ENV JAVA_OPTS ""
ENV JMX_OPTS "-javaagent:/pinpoint-agent/pinpoint-bootstrap-2.0.3.jar"
ENV applicationName ""
ENV agentId ""
ENTRYPOINT ["sh","-c","java $JAVA_OPTS $JMX_OPTS -Dpinpoint.applicationName=${applicationName} -Dpinpoint.container -Dpinpoint.agentId=${agentId} -Djava.security.egd=file:/dev/./urandom -jar /zy-hdc-service.jar --apollo.meta=${APOLLO_META} --apollo.bootstrap.enabled=true --app.id=${appId} --server.port=${appPort}"]
