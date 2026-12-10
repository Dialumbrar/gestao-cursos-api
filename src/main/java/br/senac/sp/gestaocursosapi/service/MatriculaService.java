package br.senac.sp.gestaocursosapi.service;

import br.senac.sp.gestaocursosapi.dto.*;
import br.senac.sp.gestaocursosapi.exception.RecursoNaoEncontradoException;
import br.senac.sp.gestaocursosapi.model.Aluno;
import br.senac.sp.gestaocursosapi.model.Curso;
import br.senac.sp.gestaocursosapi.model.Matricula;
import br.senac.sp.gestaocursosapi.repository.AlunoRepository;
import br.senac.sp.gestaocursosapi.repository.CursoRepository;
import br.senac.sp.gestaocursosapi.repository.MatriculaRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(
            MatriculaRepository matriculaRepository,
            AlunoRepository alunoRepository,
            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public MatriculaResponseDTO criar(MatriculaRequestDTO dto) {
        if (matriculaRepository.existsByAlunoIdAndCursoId(dto.alunoId(), dto.cursoId())) {
            throw new DataIntegrityViolationException("O aluno já está matriculado neste curso.");
        }

        Aluno aluno = alunoRepository.findById(dto.alunoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + dto.alunoId()));
        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado com ID: " + dto.cursoId()));

        Matricula matricula = new Matricula(dto.dataMatricula(), aluno, curso);
        return toResponse(matriculaRepository.save(matricula));
    }

    public List<MatriculaResponseDTO> listarTodos() {
        return matriculaRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public MatriculaResponseDTO buscarPorId(Long id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Matrícula não encontrada com ID: " + id));
        return toResponse(matricula);
    }

    public MatriculaResponseDTO atualizar(Long id, MatriculaRequestDTO dto) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Matrícula não encontrada com ID: " + id));
        Aluno aluno = alunoRepository.findById(dto.alunoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + dto.alunoId()));
        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado com ID: " + dto.cursoId()));

        matricula.setDataMatricula(dto.dataMatricula());
        matricula.setAluno(aluno);
        matricula.setCurso(curso);
        return toResponse(matriculaRepository.save(matricula));
    }

    public void deletar(Long id) {
        if (!matriculaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Matrícula não encontrada com ID: " + id);
        }
        matriculaRepository.deleteById(id);
    }

    private MatriculaResponseDTO toResponse(Matricula m) {
        return new MatriculaResponseDTO(
                m.getId(),
                m.getDataMatricula(),
                new AlunoResumoDTO(m.getAluno().getId(), m.getAluno().getNome()),
                new CursoResumoDTO(m.getCurso().getId(), m.getCurso().getTitulo())
        );
    }
}