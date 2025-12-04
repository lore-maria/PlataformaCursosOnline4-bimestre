package br.edu.ifpb.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifpb.entity.Trabalho;

public interface TrabalhoRepository extends JpaRepository<Trabalho, Long> {
    List<Trabalho> findByAlunoId(Long alunoId);
}