package br.senac.sp.gestaocursosapi.service;

import br.senac.sp.gestaocursosapi.dto.AlunoRequestDTO;
import br.senac.sp.gestaocursosapi.dto.AlunoResponseDTO;
import br.senac.sp.gestaocursosapi.exception.RecursoNaoEncontradoException;
import br.senac.sp.gestaocursosapi.model.Aluno;
import br.senac.sp.gestaocursosapi.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public AlunoResponseDTO criar(AlunoRequestDTO dto) {
        Aluno aluno = new Aluno(dto.nome(), dto.email());
        return toResponse(repository.save(aluno));
    }

    public List<AlunoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public AlunoResponseDTO buscarPorId(Long id) {
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + id));
        return toResponse(aluno);
    }

    public AlunoResponseDTO atualizar(Long id, AlunoRequestDTO dto) {
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + id));
        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        return toResponse(repository.save(aluno));
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Aluno não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    private AlunoResponseDTO toResponse(Aluno aluno) {
        return new AlunoResponseDTO(aluno.getId(), aluno.getNome(), aluno.getEmail());
    }
}