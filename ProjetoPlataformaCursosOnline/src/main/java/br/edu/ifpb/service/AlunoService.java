package br.edu.ifpb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.entity.Aluno;
import br.edu.ifpb.repository.AlunoRepository;

@Service
public class AlunoService {

    @Autowired
    protected AlunoRepository alunoRepository;

    public List<Aluno> findAll() { 
    	return alunoRepository.findAll(); 
    }
    
    public Optional<Aluno> findById(Long id) { 
    	return alunoRepository.findById(id); 
    }
    
    public Aluno save(Aluno aluno) { 
    	return alunoRepository.save(aluno); 
    }
    
    public void deleteById(Long id) { 
    	alunoRepository.deleteById(id); 
    }
}