package br.senac.sp.gestaocursosapi.repository;

import br.senac.sp.gestaocursosapi.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}