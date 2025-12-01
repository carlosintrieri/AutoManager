package com.autobots.servico;

import com.autobots.modelo.Telefone;
import com.autobots.repositorio.TelefoneRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TelefoneServico {
    
    @Autowired
    private TelefoneRepositorio repositorio;
    
    public Telefone criar(Telefone telefone) {
        return repositorio.save(telefone);
    }
    
    public List<Telefone> obterTodos() {
        return repositorio.findAll();
    }
    
    public Optional<Telefone> obterPorId(Long id) {
        return repositorio.findById(id);
    }
    
    public Telefone atualizar(Long id, Telefone telefoneAtualizado) {
        Optional<Telefone> telefoneExistente = repositorio.findById(id);
        if (telefoneExistente.isPresent()) {
            Telefone telefone = telefoneExistente.get();
            telefone.setDdd(telefoneAtualizado.getDdd());
            telefone.setNumero(telefoneAtualizado.getNumero());
            return repositorio.save(telefone);
        }
        return null;
    }
    
    public void excluir(Long id) {
        repositorio.deleteById(id);
    }
}
