package com.autobots.controle;

import com.autobots.modelo.Documento;
import com.autobots.servico.DocumentoServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/documentos")
public class DocumentoControle {
    
    @Autowired
    private DocumentoServico servico;
    
    @PostMapping
    public ResponseEntity<Documento> criar(@RequestBody Documento documento) {
        Documento documentoCriado = servico.criar(documento);
        return new ResponseEntity<>(documentoCriado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Documento>> obterTodos() {
        List<Documento> documentos = servico.obterTodos();
        return new ResponseEntity<>(documentos, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Documento> obterPorId(@PathVariable Long id) {
        Optional<Documento> documento = servico.obterPorId(id);
        return documento.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                       .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Documento> atualizar(@PathVariable Long id, @RequestBody Documento documento) {
        Documento documentoAtualizado = servico.atualizar(id, documento);
        if (documentoAtualizado != null) {
            return new ResponseEntity<>(documentoAtualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        servico.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
