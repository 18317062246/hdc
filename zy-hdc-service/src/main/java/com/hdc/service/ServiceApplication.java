package com.hdc.service;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import springfox.documentation.swagger2.annotations.EnableSwagger2;
import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure;

@EnableSwagger2
@MapperScan("com.hdc.service.mapper")
@SpringBootApplication(
		scanBasePackages = {"com.hdc.*"},
		exclude = {DruidDataSourceAutoConfigure.class})
public class ServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(ServiceApplication.class, args);
	}

}
