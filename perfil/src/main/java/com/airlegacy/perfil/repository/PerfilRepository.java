package com.airlegacy.perfil.repository;

import com.airlegacy.perfil.model.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {
    // Método mágico: Spring crea el SQL solo con leer el nombre
    // Buscará un perfil usando el ID del Usuario (no el ID de la tabla perfil)
    Optional<Perfil> findByUserId(Long userId);
}