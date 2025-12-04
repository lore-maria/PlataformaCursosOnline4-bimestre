package br.edu.ifpb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import br.edu.ifpb.entity.Usuario;
import br.edu.ifpb.repository.UsuarioRepository;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private UsuarioRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return userRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
    }

    public Usuario salvar(Usuario u) {
        if (u.getSenha() != null 
            && !u.getSenha().startsWith("$2a$") 
            && !u.getSenha().startsWith("$2b$")
            && !u.getSenha().isBlank()) {

            u.setSenha(passwordEncoder.encode(u.getSenha()));
        }

        return userRepository.save(u);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return userRepository.findById(id);
    }

    public List<Usuario> listar() {
        return userRepository.findAll();
    }

    public void deletar(Long id) {
        userRepository.deleteById(id);
    }
}
