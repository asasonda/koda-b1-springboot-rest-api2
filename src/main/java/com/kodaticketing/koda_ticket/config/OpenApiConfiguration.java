package com.kodaticketing.koda_ticket.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration(proxyBeanMethods = false)
public class OpenApiConfiguration {
    
    @Bean
    public OpenAPI kodaTicketOpenApi(){
        return new OpenAPI().info(new Info().title("Koda_Ticket").description("Ticket Management Koda Ticket").version("v1"));
    }
}
