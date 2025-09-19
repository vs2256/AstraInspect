package com.mvishal.AstraInspect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(info = @Info(title = "AstraInspect API", version = "1.0", description = "API documentation for AstraInspect application"))
@SpringBootApplication
public class AstraInspectApplication {

    public static void main(String[] args) {
        SpringApplication.run(AstraInspectApplication.class, args);
    }

}
