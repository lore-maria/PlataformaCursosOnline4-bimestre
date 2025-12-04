package br.edu.ifpb.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import br.edu.ifpb.entity.Role;
import br.edu.ifpb.entity.Usuario;
import br.edu.ifpb.repository.RoleRepository;
import br.edu.ifpb.service.UsuarioService;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping
    public String list(Model model) {
        List<Usuario> usuarios = usuarioService.listar(); // ✔ CORRIGIDO
        model.addAttribute("usuarios", usuarios);
        return "usuarioList";
    }

    @GetMapping("/form")
    public String novo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", roleRepository.findAll());
        return "usuarioForm";
    }

    @PostMapping("/save")
    public String save(Usuario usuario, @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {
        if (roleIds != null) {
            List<Role> roles = roleRepository.findAllById(roleIds);
            usuario.setRoles(roles); 
        }
        usuarioService.salvar(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        usuarioService.deletar(id); // ✔ CORRIGIDO
        return "redirect:/usuarios";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Optional<Usuario> u = usuarioService.buscarPorId(id);
        if (u.isPresent()) {
            model.addAttribute("usuario", u.get());
            model.addAttribute("roles", roleRepository.findAll());
            return "usuarioForm";
        }
        return "redirect:/usuarios";
    }
}
