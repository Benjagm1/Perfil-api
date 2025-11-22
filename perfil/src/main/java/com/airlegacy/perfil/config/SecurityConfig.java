package com.airlegacy.perfil.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // 1. Necesario para que funcionen los POST/PUT
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // 2. Configuración para APIs (No crea cookies de sesión)
            .authorizeHttpRequests(auth -> auth
                // 3. Permitir acceso libre a la documentación de Swagger
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()

                // 4. Permitir todo lo demás por ahora (Para que puedas probar tus endpoints en Swagger)
                // Cuando integres el JWT de tu compañero, cambiarás .permitAll() por .authenticated()
                .anyRequest().permitAll() 
            );

        return http.build();
    }
}