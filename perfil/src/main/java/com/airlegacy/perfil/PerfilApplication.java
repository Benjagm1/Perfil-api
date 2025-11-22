package com.airlegacy.perfil;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// ESTO AGREGA EL TÍTULO Y VERSIÓN EN LA CABECERA DE SWAGGER
@OpenAPIDefinition(
    info = @Info(
        title = "API de Perfiles (Microservicio 3)",
        version = "1.0.0",
        description = "Gestiona la información pública de los usuarios (Bio, Foto, Nombre)."
    )
)
public class PerfilApplication {
    public static void main(String[] args) {
        SpringApplication.run(PerfilApplication.class, args);
    }
}