package br.edu.ifpb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpb.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

}
