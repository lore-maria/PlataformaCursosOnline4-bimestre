package br.edu.ifpb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.entity.Role;
import br.edu.ifpb.service.RoleService;

@Controller
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("roles", roleService.listar());
        model.addAttribute("role", new Role());
        return "roleList";
    }

    @PostMapping("/save")
    public String save(Role role) {
        if (role.getNome() != null && !role.getNome().startsWith("ROLE_")) {
            role.setNome("ROLE_" + role.getNome());
        }

        roleService.salvar(role);
        return "redirect:/roles";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        try {
            roleService.deletar(id);
            return "redirect:/roles?sucesso=deletado";
        } catch (Exception e) {
            return "redirect:/roles?erro=naoPodeExcluir";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Role role = roleService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Perfil não encontrado: " + id));

        model.addAttribute("role", role);
        return "roleForm";
    }
}
