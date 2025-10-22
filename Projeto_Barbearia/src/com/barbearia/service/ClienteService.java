package com.barbearia.service;

import com.barbearia.model.Cliente;
import com.barbearia.repository.clienteRepository;
import java.util.List;

public class ClienteService {
    private clienteRepository repository = new clienteRepository();
    private int proximoId = 1;

    public void cadastrarCliente(String nome, String telefone) {
        Cliente cliente = new Cliente(proximoId++, nome, telefone);
        repository.adicionar(cliente);
    }

    public List<Cliente> listarClientes() {
        return repository.listar();
    }

    public Cliente buscarCliente(int id) {
        return repository.buscarPorId(id);
    }

    public boolean editarCliente(int id, String novoNome, String novoTelefone) {
        Cliente cliente = repository.buscarPorId(id);
        if (cliente != null) {
            cliente.setNome(novoNome);
            cliente.setTelefone(novoTelefone);
            return true;
        }
        return false;
    }

    public boolean removerCliente(int id) {
        Cliente cliente = repository.buscarPorId(id);
        if (cliente != null) {
            repository.remover(cliente);
            return true;
        }
        return false;
    }
}
