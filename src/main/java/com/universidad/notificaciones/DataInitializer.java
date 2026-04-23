package com.universidad.notificaciones;

import com.universidad.notificaciones.model.Usuario;
import com.universidad.notificaciones.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;

    public DataInitializer(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            Usuario testUser = new Usuario();
            testUser.setNombre("Estudiante Prueba");
            testUser.setIdentificacion("123456789");
            testUser.setEmail("estudiante@universidad.edu");
            testUser.setNumeroCelular("3001234567");
            testUser.setTokenAppMovil("TOKEN_APP_123");
            usuarioRepository.save(testUser);
            System.out.println("Usuario de prueba creado con identificación: 123456789");
        }
    }
}
