package br.edu.ifpb.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.edu.ifpb.entity.Trabalho;
import br.edu.ifpb.service.AlunoService;
import br.edu.ifpb.service.TrabalhoService;


@Controller
@RequestMapping("/trabalho")
public class TrabalhoController {

    @Autowired
    private TrabalhoService trabalhoService;

    @Autowired
    private AlunoService alunoService;

    @GetMapping("/list")
    public String listTrabalhos(Model model) {
        model.addAttribute("trabalhos", trabalhoService.findAll());
        return "trabalhoList";
    }

    @GetMapping("/form")
    public String formTrabalho(Model model) {
        model.addAttribute("trabalho", new Trabalho());
        model.addAttribute("alunos", alunoService.findAll());
        model.addAttribute("statusValues", Trabalho.StatusTrabalho.values());
        return "cadastrarTrabalho";
    }

    @GetMapping("/edit/{id}")
    public String editTrabalho(@PathVariable Long id, Model model) {
        Optional<Trabalho> t = trabalhoService.findById(id);
        if (t.isPresent()) {
            model.addAttribute("trabalho", t.get());
            model.addAttribute("alunos", alunoService.findAll());
            model.addAttribute("statusValues", Trabalho.StatusTrabalho.values());
            return "cadastrarTrabalho";
        }
        model.addAttribute("mensagemErro", "Trabalho não encontrado");
        return listTrabalhos(model);
    }

    @PostMapping("/save")
    public String saveTrabalho(@ModelAttribute Trabalho trabalho,
                               @RequestParam(value="alunoId", required=false) Long alunoId,
                               Model model) {
        if (alunoId != null) {
            alunoService.findById(alunoId).ifPresent(a -> trabalho.setAluno(a));
        }

        try {
            trabalhoService.save(trabalho);
            model.addAttribute("mensagemSucesso", "Salvo com sucesso!");
            return listTrabalhos(model);
        } catch (jakarta.validation.ConstraintViolationException e) {
            
            model.addAttribute("mensagemErro", "A nota deve estar entre 0 e 100.");
        } catch (Exception e) {
            
            model.addAttribute("mensagemErro", "Ocorreu um erro ao salvar o trabalho.");
        }

        model.addAttribute("alunos", alunoService.findAll());
        model.addAttribute("statusValues", Trabalho.StatusTrabalho.values());
        return "cadastrarTrabalho";
    }

    @GetMapping("/delete/{id}")
    public String deleteTrabalho(@PathVariable Long id, Model model) {
        trabalhoService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Deletado com sucesso!");
        return listTrabalhos(model);
    }
}
