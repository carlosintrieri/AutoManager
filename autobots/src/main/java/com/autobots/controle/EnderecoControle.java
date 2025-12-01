package com.autobots.controle;

import com.autobots.modelo.Endereco;
import com.autobots.servico.EnderecoServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/enderecos")
public class EnderecoControle {
    
    @Autowired
    private EnderecoServico servico;
    
    @PostMapping
    public ResponseEntity<Endereco> criar(@RequestBody Endereco endereco) {
        Endereco enderecoCriado = servico.criar(endereco);
        return new ResponseEntity<>(enderecoCriado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Endereco>> obterTodos() {
        List<Endereco> enderecos = servico.obterTodos();
        return new ResponseEntity<>(enderecos, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Endereco> obterPorId(@PathVariable Long id) {
        Optional<Endereco> endereco = servico.obterPorId(id);
        return endereco.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                      .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Endereco> atualizar(@PathVariable Long id, @RequestBody Endereco endereco) {
        Endereco enderecoAtualizado = servico.atualizar(id, endereco);
        if (enderecoAtualizado != null) {
            return new ResponseEntity<>(enderecoAtualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        servico.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
