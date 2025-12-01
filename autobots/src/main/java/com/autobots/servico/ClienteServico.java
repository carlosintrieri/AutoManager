package com.autobots.servico;

import com.autobots.modelo.Cliente;
import com.autobots.modelo.Documento;
import com.autobots.modelo.Telefone;
import com.autobots.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteServico {

    @Autowired
    private ClienteRepositorio repositorio;

    public Cliente criar(Cliente cliente) {
        // Inicializa listas vazias se forem null
        if (cliente.getDocumentos() == null) {
            cliente.setDocumentos(new ArrayList<>());
        }
        if (cliente.getTelefones() == null) {
            cliente.setTelefones(new ArrayList<>());
        }
        return repositorio.save(cliente);
    }

    public List<Cliente> obterTodos() {
        return repositorio.findAll();
    }

    public Optional<Cliente> obterPorId(Long id) {
        return repositorio.findById(id);
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Optional<Cliente> clienteExistente = repositorio.findById(id);
        if (clienteExistente.isPresent()) {
            Cliente cliente = clienteExistente.get();

            // Atualiza campos simples
            cliente.setNome(clienteAtualizado.getNome());
            cliente.setNomeSocial(clienteAtualizado.getNomeSocial());
            cliente.setDataNascimento(clienteAtualizado.getDataNascimento());
            cliente.setEndereco(clienteAtualizado.getEndereco());

            // Atualiza documentos corretamente
            if (cliente.getDocumentos() == null) {
                cliente.setDocumentos(new ArrayList<>());
            }
            cliente.getDocumentos().clear();
            if (clienteAtualizado.getDocumentos() != null) {
                cliente.getDocumentos().addAll(clienteAtualizado.getDocumentos());
            }

            // Atualiza telefones corretamente
            if (cliente.getTelefones() == null) {
                cliente.setTelefones(new ArrayList<>());
            }
            cliente.getTelefones().clear();
            if (clienteAtualizado.getTelefones() != null) {
                cliente.getTelefones().addAll(clienteAtualizado.getTelefones());
            }

            return repositorio.save(cliente);
        }
        return null; // ou lançar exceção de "Cliente não encontrado"
    }

    public void excluir(Long id) {
        repositorio.deleteById(id);
    }
}
