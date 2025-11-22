package com.airlegacy.perfil.service;

import com.airlegacy.perfil.model.Perfil;
import com.airlegacy.perfil.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    // Obtener perfil por UserID (Para el GET /api/profiles/{userId})
    public Perfil obtenerPorUserId(Long userId) {
        return perfilRepository.findByUserId(userId)
                .orElse(null); // Si no existe, devuelve null (luego controlamos el 404)
    }

    // Crear o Actualizar perfil (Para el PUT /api/profiles/me)
    public Perfil actualizarPerfil(Long userId, Perfil datosNuevos) {
        // Buscamos si ya existe el perfil de este usuario
        Optional<Perfil> perfilExistente = perfilRepository.findByUserId(userId);

        Perfil perfil;
        if (perfilExistente.isPresent()) {
            // Si existe, lo editamos
            perfil = perfilExistente.get();
        } else {
            // Si no existe (es la primera vez), creamos uno nuevo
            perfil = new Perfil();
            perfil.setUserId(userId);
            perfil.setEmail(datosNuevos.getEmail()); // El email usualmente no cambia, pero lo setemos al inicio
        }

        // Actualizamos los campos editables
        perfil.setNombre(datosNuevos.getNombre());
        perfil.setBiografia(datosNuevos.getBiografia());
        perfil.setFotoDePerfilUrl(datosNuevos.getFotoDePerfilUrl());

        return perfilRepository.save(perfil);
    }
    
    // Método extra por si quieres ver todos (útil para debug)
    public List<Perfil> listarTodos() {
        return perfilRepository.findAll();
    }
}