#!/bin/bash
echo '请输入docker版本号'
read version
docker build -t hdc.java.service:v${version} .;
docker tag hdc.java.service:v${version} docker.centaline.com.cn/hdc.java.service:v${version};
docker push docker.centaline.com.cn/hdc.java.service:v${version};
current_time=$(date  +%Y%m%d-%H%M%S);
echo '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~完成时间'${current_time}'~~~~版本号为'${version} '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~'
