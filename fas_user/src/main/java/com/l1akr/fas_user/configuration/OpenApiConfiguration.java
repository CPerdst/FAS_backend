package com.l1akr.fas_user.configuration;

import com.alibaba.cloud.nacos.NacosDiscoveryProperties;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class OpenApiConfiguration {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("FAS User API")
                        .version("1.0")
                        .description("FAS 用户模块接口文档")
                        .contact(new Contact()
                                .name("l1Akr")
                                .email("2539439359@qq.com")
                                .url("http://github.com/cperdst")));
    }

    @Bean
    public NacosDiscoveryProperties nacosDiscoveryProperties() {
        NacosDiscoveryProperties nacosDiscoveryProperties = new NacosDiscoveryProperties();
        nacosDiscoveryProperties.getMetadata().put("grpc.port", "9090");
        return nacosDiscoveryProperties;
    }

}
