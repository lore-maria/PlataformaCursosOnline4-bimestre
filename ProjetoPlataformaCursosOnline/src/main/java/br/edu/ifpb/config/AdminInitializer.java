package br.edu.ifpb.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.edu.ifpb.entity.Role;
import br.edu.ifpb.entity.Usuario;
import br.edu.ifpb.repository.RoleRepository;
import br.edu.ifpb.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner initAdmin(
            UsuarioRepository usuarioRepository,
            RoleRepository roleRepository,
            PasswordEncoder encoder) {

        return args -> {

            // Cria papel ROLE_ADMIN caso não exista
            Role adminRole = roleRepository.findByNome("ROLE_ADMIN")
                    .orElseGet(() -> {
                        Role r = new Role();
                        r.setNome("ROLE_ADMIN");
                        return roleRepository.save(r);
                    });

            // Cria usuário admin se não existir
            if (usuarioRepository.findByLogin("admin").isEmpty()) {

                Usuario admin = new Usuario();
                admin.setNome("Administrador");
                admin.setMatricula("0001");
                admin.setLogin("admin");
                admin.setSenha(encoder.encode("admin")); // senha criptografada
                admin.setEmail("admin@ifpb.edu.br");
                admin.setRoles(List.of(adminRole));

                usuarioRepository.save(admin);

                System.out.println("#########################################");
                System.out.println("# USUÁRIO ADMIN CRIADO AUTOMATICAMENTE #");
                System.out.println("# Login: admin | Senha: admin          #");
                System.out.println("#########################################");
            }
        };
    }
}

