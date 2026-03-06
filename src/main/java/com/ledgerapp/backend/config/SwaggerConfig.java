package com.ledgerapp.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI tjocApi() {

        return new OpenAPI()
                .info(new Info()
                        .title("TJOC Ledger Payment API")
                        .description("TJOC Financial Ledger and Transaction Processing API")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TJOC Engineering")
                                .email("engineering@tjoc.com")
                        )
                )
                .servers(List.of(
                        new Server().url("http://localhost:8080").description("Local Environment")
                ));
    }
}