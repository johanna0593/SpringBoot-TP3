package com.tp3.crud.service;

import com.tp3.crud.model.Funcionario;
import com.tp3.crud.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.tp3.crud.exception.FuncionarioNotFoundException;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    public Optional<Funcionario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Funcionario salvar(Funcionario funcionario) {
        return repository.save(funcionario);
    }

    public Funcionario atualizar(Long id, Funcionario funcionario) {
        if (!repository.existsById(id)) {
            throw new FuncionarioNotFoundException(id);
        }
        funcionario.setId(id);
        return repository.save(funcionario);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new FuncionarioNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
