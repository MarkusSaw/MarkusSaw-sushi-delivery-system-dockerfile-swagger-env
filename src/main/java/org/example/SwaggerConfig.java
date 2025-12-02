package org.example;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sushi Delivery API")
                        .version("1.0.0")
                        .description("API для службы доставки суши")
                        .contact(new Contact()
                                .name("Sushi Delivery Team")
                                .email("support@sushi-delivery.ru")));
    }
}