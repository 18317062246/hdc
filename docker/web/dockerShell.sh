#!/bin/bash
docker build -t zy-hdc-site-web:v${docker-version} .;
docker tag zy-hdc-site-web:v${docker-version} harbor.centaline.com.cn/house730/zy-hdc-site-web:v${docker-version};
docker push harbor.centaline.com.cn/house730/zy-hdc-site-web:v${docker-version};
current_time=$(date  +%Y%m%d-%H%M%S);
echo '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~完成时间'${current_time}'~~~~版本号为'${docker-version} '~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~'
