package com.delivery.pay_rider.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PayRider API 명세서")
                        .description("이커머스 및 배달 플랫폼 모델: 선착순 쿠폰 발급 & 대용량 정산 시스템")
                        .version("v1.0.0"));
    }
}