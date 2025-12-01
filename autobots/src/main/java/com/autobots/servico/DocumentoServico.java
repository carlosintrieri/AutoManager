package com.autobots.servico;

import com.autobots.modelo.Documento;
import com.autobots.repositorio.DocumentoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentoServico {
    
    @Autowired
    private DocumentoRepositorio repositorio;
    
    public Documento criar(Documento documento) {
        return repositorio.save(documento);
    }
    
    public List<Documento> obterTodos() {
        return repositorio.findAll();
    }
    
    public Optional<Documento> obterPorId(Long id) {
        return repositorio.findById(id);
    }
    
    public Documento atualizar(Long id, Documento documentoAtualizado) {
        Optional<Documento> documentoExistente = repositorio.findById(id);
        if (documentoExistente.isPresent()) {
            Documento documento = documentoExistente.get();
            documento.setTipo(documentoAtualizado.getTipo());
            documento.setNumero(documentoAtualizado.getNumero());
            return repositorio.save(documento);
        }
        return null;
    }
    
    public void excluir(Long id) {
        repositorio.deleteById(id);
    }
}
