package com.airlegacy.perfil.config;

import com.airlegacy.perfil.model.Perfil;
import com.airlegacy.perfil.repository.PerfilRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner initDatabase(PerfilRepository repository) {
        return args -> {
            // Si no hay perfiles, creamos uno de prueba
            if (repository.count() == 0) {
                Perfil perfil = new Perfil();
                perfil.setUserId(1L); // El ID simulado del usuario
                perfil.setEmail("admin@airlegacy.com");
                perfil.setNombre("Admin AirLegacy");
                perfil.setBiografia("Perfil generado automáticamente por DataLoader");
                perfil.setFotoDePerfilUrl("https://ui-avatars.com/api/?name=Admin");

                repository.save(perfil);
                System.out.println("--> DataLoader: Perfil de prueba creado exitosamente.");
            }
        };
    }
}