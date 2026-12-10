package br.senac.sp.gestaocursosapi.repository;

import br.senac.sp.gestaocursosapi.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    boolean existsByAlunoIdAndCursoId(Long alunoId, Long cursoId);
}