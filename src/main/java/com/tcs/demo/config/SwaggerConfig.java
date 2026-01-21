package com.tcs.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI ticketBookingAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ticket Booking API")
                        .description("Spring Boot CRUD API for Ticket Booking System")
                        .version("1.0"));
    }
}
