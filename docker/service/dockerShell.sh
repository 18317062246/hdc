#!/bin/bash
docker build -t hdc-java-service:v${docker-version} .;
docker tag hdc-java-service:v${docker-version} harbor.centaline.com.cn/house730/hdc-java-service:v${docker-version};
docker push harbor.centaline.com.cn/house730/hdc-java-service:v${docker-version};
current_time=$(date  +%Y%m%d-%H%M%S);
echo '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~完成时间'${current_time}'~~~~版本号为'${docker-version} '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~'
