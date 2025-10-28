package com.barbearia.repository;

import com.barbearia.model.Servico;
import java.util.ArrayList;
import java.util.List;

public class servicoRepository {
    
    private List<Servico> servicos = new ArrayList<>();

    public void adicionarServico(Servico servico){
        servicos.add(servico);
    }

    public List<Servico> listar(){
        return servicos;
    }

    public Servico buscarServicoPorId(int id){
        for(Servico s : servicos){
            if(s.getId() == id) return s;
        }

        return null;
    }



    public void removerServico(Servico servico){
        servicos.remove(servico);
    }
}
