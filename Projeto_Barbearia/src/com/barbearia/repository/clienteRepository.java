package com.barbearia.repository;

import com.barbearia.model.Cliente;
import java.util.ArrayList;
import java.util.List;

public class clienteRepository {
    private List<Cliente> clientes = new ArrayList<>();

    public void adicionar(Cliente cliente) {
        clientes.add(cliente);
    }

    public List<Cliente> listar() {
        return clientes;
    }

    public Cliente buscarPorId(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public void remover(Cliente cliente) {
        clientes.remove(cliente);
    }
}
