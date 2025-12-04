package br.edu.ifpb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.service.EnderecoService;


@Controller
@RequestMapping("/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @GetMapping("/list")
    public String listEnderecos(Model model) {
        model.addAttribute("enderecos", enderecoService.findAll());
        return "enderecoList";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteEndereco(@PathVariable Long id, Model model) {
        try {
            enderecoService.deleteById(id);
        } catch (Exception e) {
            model.addAttribute("error", "Não é possível excluir o endereço: ele está vinculado a um aluno.");
            model.addAttribute("enderecos", enderecoService.findAll());
            return "enderecoList";
        }
        return "redirect:/endereco/list";
    }

}
