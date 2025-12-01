package com.autobots.servico;

import com.autobots.modelo.Endereco;
import com.autobots.repositorio.EnderecoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnderecoServico {
    
    @Autowired
    private EnderecoRepositorio repositorio;
    
    public Endereco criar(Endereco endereco) {
        return repositorio.save(endereco);
    }
    
    public List<Endereco> obterTodos() {
        return repositorio.findAll();
    }
    
    public Optional<Endereco> obterPorId(Long id) {
        return repositorio.findById(id);
    }
    
    public Endereco atualizar(Long id, Endereco enderecoAtualizado) {
        Optional<Endereco> enderecoExistente = repositorio.findById(id);
        if (enderecoExistente.isPresent()) {
            Endereco endereco = enderecoExistente.get();
            endereco.setEstado(enderecoAtualizado.getEstado());
            endereco.setCidade(enderecoAtualizado.getCidade());
            endereco.setBairro(enderecoAtualizado.getBairro());
            endereco.setRua(enderecoAtualizado.getRua());
            endereco.setNumero(enderecoAtualizado.getNumero());
            endereco.setCodigoPostal(enderecoAtualizado.getCodigoPostal());
            endereco.setInformacoesAdicionais(enderecoAtualizado.getInformacoesAdicionais());
            return repositorio.save(endereco);
        }
        return null;
    }
    
    public void excluir(Long id) {
        repositorio.deleteById(id);
    }
}
