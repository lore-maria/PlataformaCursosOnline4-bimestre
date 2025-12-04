package br.edu.ifpb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.entity.Trabalho;
import br.edu.ifpb.repository.TrabalhoRepository;

@Service
public class TrabalhoService {

    @Autowired
    protected TrabalhoRepository trabalhoRepository;

    public List<Trabalho> findAll() { 
    	return trabalhoRepository.findAll(); 
    }
    
    public Optional<Trabalho> findById(Long id) { 
    	return trabalhoRepository.findById(id); 
    }
    
    public Trabalho save(Trabalho t) { 
    	return trabalhoRepository.save(t); 
    }
    
    public void deleteById(Long id) { 
    	trabalhoRepository.deleteById(id); 
    }
    
    public List<Trabalho> findByAlunoId(Long alunoId) { 
    	return trabalhoRepository.findByAlunoId(alunoId); 
    }
}
