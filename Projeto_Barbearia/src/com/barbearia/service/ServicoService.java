package com.barbearia.service;

import com.barbearia.model.Servico;
import com.barbearia.repository.servicoRepository;
import java.util.List;

public class ServicoService {
    private servicoRepository repository = new servicoRepository();
    private int proximoId = 1;

    public void cadastrarServico(String nome, double preco, int duracao) {
        Servico servico = new Servico(proximoId++, nome, preco, duracao);
        repository.adicionarServico(servico);
    }

    public List<Servico> listarServicos() {
        if(repository.listar().isEmpty()){
            System.out.println("Nenhum serviço cadastrado.");
        }

        return repository.listar();
    }

    public Servico buscarServico(int id) {
        return repository.buscarServicoPorId(id);
    }

    public boolean editarServico(int id, String novoNome, double novoPreco, int novaDuracao) {
        Servico servico = repository.buscarServicoPorId(id);
        if (servico != null) {
            servico.setNome(novoNome);
            servico.setPreco(novoPreco);
            servico.setDuracaoMinutos(novaDuracao);
            return true;
        }
        return false;
    }

    public boolean removerServico(int id) {
        Servico servico = repository.buscarServicoPorId(id);
        if (servico != null) {
            repository.removerServico(servico);
            return true;
        }
        return false;
    }
}
