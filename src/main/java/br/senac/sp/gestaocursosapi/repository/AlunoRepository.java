package br.senac.sp.gestaocursosapi.repository;

import br.senac.sp.gestaocursosapi.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}