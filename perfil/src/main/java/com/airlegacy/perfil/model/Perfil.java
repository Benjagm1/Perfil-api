package com.airlegacy.perfil.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "perfiles")
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY) // Para que no salga en el POST
    private Long id;

    @Column(unique = true, nullable = false)
    @Schema(description = "ID del usuario dueño del perfil", example = "1")
    private Long userId; 

    @Column(nullable = false)
    @Schema(description = "Correo electrónico de contacto", example = "usuario@airlegacy.com")
    private String email;

    @Schema(description = "Nombre visible del usuario", example = "Benjamín Garrido")
    private String nombre;
    
    @Schema(description = "Descripción corta del usuario", example = "Estudiante de veterinaria y Gamer")
    private String biografia;
    
    @Schema(description = "URL de la foto", example = "https://i.imgur.com/foto.jpg")
    private String fotoDePerfilUrl;
}