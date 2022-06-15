package com.hdc.service.config;


import com.hdc.utils.ConstantUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.ParameterBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.schema.ModelRef;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Parameter;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.ArrayList;
import java.util.List;


/// <summary>
/// 必填参数 请求头
/// </summary>
@Configuration
@EnableSwagger2
public class SwaggerConfig {
    @Bean
    public Docket createRestApi() {
        List<Parameter> parameters = new ArrayList<>();
        ParameterBuilder tokenParameterBuilder = new ParameterBuilder();
        tokenParameterBuilder.name(ConstantUtils.WEB_TOKEN) // Updates the parameter name
                .description("用户token")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .required(false)
                .build();
        parameters.add(tokenParameterBuilder.build());

        ParameterBuilder atokenParameterBuilder = new ParameterBuilder();
        atokenParameterBuilder.name(ConstantUtils.A_TOKEN) // Updates the parameter name
                .description("A+ token")
                .modelRef(new ModelRef("string"))
                .parameterType("header")
                .required(false)
                .build();
        parameters.add(atokenParameterBuilder.build());

        ParameterBuilder cityIdParameterBuilder = new ParameterBuilder();
        cityIdParameterBuilder.name(ConstantUtils.CITYID) // Updates the parameter name
                .description("城市ID")
                .modelRef(new ModelRef("int"))
                .parameterType("header")
                .required(true)
                .build();
        parameters.add(cityIdParameterBuilder.build());

        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage("com.hdc.service.controller"))
                .paths(PathSelectors.any())
                .build()
                .globalOperationParameters(parameters);
    }

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("Hdc 接口文档")
                .version("1.0")
                .build();
    }
}