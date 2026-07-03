package com.conaf.incendios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
    info = @Info(
        title = "MS-02 Coordinación de Incendios",
        version = "1.0.0",
        description = "Microservicio para registrar, monitorear focos de incendios forestales y coordinar brigadas en terreno - CONAF"
    )
)
@SpringBootApplication
public class IncendiosApplication {

    public static void main(String[] args) {
        SpringApplication.run(IncendiosApplication.class, args);
    }
}
