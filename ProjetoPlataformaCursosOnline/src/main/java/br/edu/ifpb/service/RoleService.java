package br.edu.ifpb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.edu.ifpb.entity.Role;
import br.edu.ifpb.repository.RoleRepository;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    public List<Role> listar() {
        return roleRepository.findAll();
    }

    public Role salvar(Role role) {
        return roleRepository.save(role);
    }

    public void deletar(Long id) {
        roleRepository.deleteById(id);
    }

    public Optional<Role> buscarPorId(Long id) {
        return roleRepository.findById(id);
    }
}
