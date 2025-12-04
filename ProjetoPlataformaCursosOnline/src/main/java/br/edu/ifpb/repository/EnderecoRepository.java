package br.edu.ifpb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpb.entity.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
