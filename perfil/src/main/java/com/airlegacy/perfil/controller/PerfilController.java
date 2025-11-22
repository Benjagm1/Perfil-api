package com.airlegacy.perfil.controller;

import com.airlegacy.perfil.model.Perfil;
import com.airlegacy.perfil.service.PerfilService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/profiles")
@Tag(name = "Gestión de Perfiles", description = "Endpoints para ver y editar perfiles de usuario") // Título de la sección
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @Operation(summary = "Obtener perfil público", description = "Busca el perfil completo usando el ID del usuario")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Perfil encontrado exitosamente"),
        @ApiResponse(responseCode = "404", description = "El usuario no tiene perfil creado aún")
    })
    @GetMapping("/{userId}")
    public ResponseEntity<Perfil> obtenerPerfil(
            @Parameter(description = "ID del usuario a buscar") @PathVariable Long userId) {
        
        Perfil perfil = perfilService.obtenerPorUserId(userId);
        if (perfil == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(perfil);
    }

    @Operation(summary = "Actualizar mi perfil", description = "Permite al usuario autenticado modificar su nombre, bio y foto")
    @ApiResponse(responseCode = "200", description = "Perfil actualizado correctamente")
    @PutMapping("/me")
    public ResponseEntity<Perfil> actualizarMiPerfil(
            @Parameter(description = "ID del usuario (Simulado por Header)") 
            @RequestHeader(value = "UsuarioId", defaultValue = "1") Long userId, 
            @RequestBody Perfil datos) {
        
        Perfil perfilActualizado = perfilService.actualizarPerfil(userId, datos);
        return ResponseEntity.ok(perfilActualizado);
    }
}