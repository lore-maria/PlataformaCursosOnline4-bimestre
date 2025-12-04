package br.edu.ifpb.controller;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.entity.Aluno;
import br.edu.ifpb.service.AlunoService;


@Controller
@RequestMapping("/aluno")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @GetMapping("/list")
    public String listAlunos(Model model) {
        model.addAttribute("alunos", alunoService.findAll());
        return "alunoList";
    }

    @GetMapping("/form")
    public String formAluno(Model model) {
        model.addAttribute("aluno", new Aluno());
        return "cadastrarAluno";
    }

    @GetMapping("/edit/{id}")
    public String editAluno(@PathVariable Long id, Model model) {
        Optional<Aluno> a = alunoService.findById(id);
        if (a.isPresent()) {
            model.addAttribute("aluno", a.get());
            return "cadastrarAluno";
        }
        model.addAttribute("mensagemErro", "Aluno não encontrado");
        return listAlunos(model);
    }

    @PostMapping("/save")
    public String saveAluno(@ModelAttribute Aluno aluno, Model model) {
        if (aluno.getDataCadastro() == null) {
            aluno.setDataCadastro(LocalDate.now());
        }
        alunoService.save(aluno);
        model.addAttribute("mensagemSucesso", "Salvo com sucesso!");
        return listAlunos(model);
    }

    @GetMapping("/delete/{id}")
    public String deleteAluno(@PathVariable Long id, Model model) {
        alunoService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Deletado com sucesso!");
        return listAlunos(model);
    }
}
