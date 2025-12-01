package com.autobots.controle;

import com.autobots.modelo.Cliente;
import com.autobots.servico.ClienteServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteControle {
    
    @Autowired
    private ClienteServico servico;
    
    @PostMapping
    public ResponseEntity<Cliente> criar(@RequestBody Cliente cliente) {
        cliente.setDataCadastro(new Date());
        Cliente clienteCriado = servico.criar(cliente);
        return new ResponseEntity<>(clienteCriado, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Cliente>> obterTodos() {
        List<Cliente> clientes = servico.obterTodos();
        return new ResponseEntity<>(clientes, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obterPorId(@PathVariable Long id) {
        Optional<Cliente> cliente = servico.obterPorId(id);
        return cliente.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                     .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        Cliente clienteAtualizado = servico.atualizar(id, cliente);
        if (clienteAtualizado != null) {
            return new ResponseEntity<>(clienteAtualizado, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        servico.excluir(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
