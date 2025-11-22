package com.airlegacy.perfil;

import com.airlegacy.perfil.model.Perfil;
import com.airlegacy.perfil.repository.PerfilRepository;
import com.airlegacy.perfil.service.PerfilService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class) // Activamos Mockito
public class PerfilServiceTest {

    @Mock // El repositorio falso
    private PerfilRepository perfilRepository;

    @InjectMocks // El servicio real con el repo falso adentro
    private PerfilService perfilService;

    @Test
    public void deberiaActualizarOCrearPerfil() {
        // 1. ARRANGE (Preparar el escenario)
        Long userId = 99L;
        
        // Datos que simulan venir del Frontend
        Perfil datosNuevos = new Perfil();
        datosNuevos.setNombre("Benjamin Pro");
        datosNuevos.setBiografia("Testing con Mockito");
        datosNuevos.setEmail("benja@test.com");
        datosNuevos.setFotoDePerfilUrl("img.jpg");

        // Simulamos: "Cuando busques por ID 99, di que NO existe nadie todavía (Optional.empty)"
        // Esto fuerza al servicio a crear uno nuevo.
        when(perfilRepository.findByUserId(userId)).thenReturn(Optional.empty());

        // Simulamos: "Cuando guardes cualquier perfil, devuélvelo tal cual"
        when(perfilRepository.save(any(Perfil.class))).thenAnswer(invocation -> {
            return invocation.getArgument(0);
        });

        // 2. ACT (Ejecutar la acción real)
        Perfil resultado = perfilService.actualizarPerfil(userId, datosNuevos);

        // 3. ASSERT (Verificar que funcionó)
        assertNotNull(resultado, "El perfil no debería ser nulo");
        assertEquals("Benjamin Pro", resultado.getNombre()); // ¿Se guardó el nombre?
        assertEquals(99L, resultado.getUserId()); // ¿Se asignó el ID de usuario correcto?
        
        System.out.println("--> Test Perfil: ¡Logrado con éxito!");
    }
}