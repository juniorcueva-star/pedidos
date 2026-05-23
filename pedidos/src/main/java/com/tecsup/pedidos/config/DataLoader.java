package com.tecsup.pedidos.config;

import com.tecsup.pedidos.entity.Usuario;
import com.tecsup.pedidos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (usuarioRepository.findByUsername("admin").isEmpty()) {
            Usuario admin = Usuario.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .rol("ROLE_ADMIN")
                    .build();

            usuarioRepository.save(admin);
        }

        if (usuarioRepository.findByUsername("user").isEmpty()) {
            Usuario user = Usuario.builder()
                    .username("user")
                    .password(passwordEncoder.encode("user123"))
                    .rol("ROLE_USER")
                    .build();

            usuarioRepository.save(user);
        }
    }
}