package com.vendas.controller;

import com.vendas.service.VendaService;
import com.vendas.dao.ClienteDAO;

public class VendaController {

    public void vender(int clienteId, int produtoId){

        try {
            String nome = ClienteDAO.buscarNome(clienteId);

            boolean ok = VendaService.realizarVenda(clienteId, produtoId);

            if(ok){
                System.out.println("Venda realizada para " + nome);
            } else {
                System.out.println("Erro na venda para " + nome);
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
