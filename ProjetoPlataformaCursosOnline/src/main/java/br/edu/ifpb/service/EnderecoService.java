package br.edu.ifpb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.edu.ifpb.entity.Endereco;
import br.edu.ifpb.repository.EnderecoRepository;

@Service
public class EnderecoService {

    @Autowired
    protected EnderecoRepository enderecoRepository;

    public List<Endereco> findAll() { 
    	return enderecoRepository.findAll(); 
    }
    
    public Optional<Endereco> findById(Long id) { 
    	return enderecoRepository.findById(id); 
    }
    
    public Endereco save(Endereco e) { 
    	return enderecoRepository.save(e);
    }
    
    public void deleteById(Long id) { 
    	enderecoRepository.deleteById(id); 
    }
    
}
