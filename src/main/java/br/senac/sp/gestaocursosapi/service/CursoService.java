package br.senac.sp.gestaocursosapi.service;

import br.senac.sp.gestaocursosapi.dto.CursoRequestDTO;
import br.senac.sp.gestaocursosapi.dto.CursoResponseDTO;
import br.senac.sp.gestaocursosapi.exception.RecursoNaoEncontradoException;
import br.senac.sp.gestaocursosapi.model.Curso;
import br.senac.sp.gestaocursosapi.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public CursoResponseDTO criar(CursoRequestDTO dto) {
        Curso curso = new Curso(dto.titulo(), dto.cargaHoraria(), dto.ativo());
        return toResponse(repository.save(curso));
    }

    public List<CursoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public CursoResponseDTO buscarPorId(Long id) {
        Curso curso = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado com ID: " + id));
        return toResponse(curso);
    }

    public CursoResponseDTO atualizar(Long id, CursoRequestDTO dto) {
        Curso curso = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado com ID: " + id));
        curso.setTitulo(dto.titulo());
        curso.setCargaHoraria(dto.cargaHoraria());
        curso.setAtivo(dto.ativo());
        return toResponse(repository.save(curso));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Curso não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    private CursoResponseDTO toResponse(Curso curso) {
        return new CursoResponseDTO(curso.getId(), curso.getTitulo(), curso.getCargaHoraria(), curso.getAtivo());
    }
}