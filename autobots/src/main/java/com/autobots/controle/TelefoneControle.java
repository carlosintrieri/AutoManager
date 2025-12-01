package com.autobots.controle;

import com.autobots.modelo.Telefone;
import com.autobots.servico.TelefoneServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/telefones")
public class TelefoneControle {
    
    @Autowired
    private TelefoneServico servico;
    
    @PostMapping
    public ResponseEntity<Telefone> criar(@RequestBody Telefone telefone) {
        Telefone telefoneCriado = servico.criar(telefone);
        return new ResponseEntity<>(telefoneCriado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Telefone>> obterTodos() {
        List<Telefone> telefones = servico.obterTodos();
        return new ResponseEntity<>(telefones, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Telefone> obterPorId(@PathVariable Long id) {
        Optional<Telefone> telefone = servico.obterPorId(id);
        return telefone.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                      .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Telefone> atualizar(@PathVariable Long id, @RequestBody Telefone telefone) {
        Telefone telefoneAtualizado = servico.atualizar(id, telefone);
        if (telefoneAtualizado != null) {
            return new ResponseEntity<>(telefoneAtualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        servico.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
