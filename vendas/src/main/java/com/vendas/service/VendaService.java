package com.vendas.service;

import com.vendas.dao.*;
import java.sql.*;

public class VendaService {

    public static boolean realizarVenda(int clienteId, int produtoId){
        try{

            ResultSet rs = ProdutoDAO.buscarProduto(produtoId);

            if(!rs.next() || rs.getInt("qtd_estoque") <= 0){
                System.out.println("Sem estoque!");
                return false;
            }

            double preco = rs.getDouble("preco");

            int total = VendaDAO.contarVendasCliente(clienteId);

            if(total >= 3){
                System.out.println("Cliente atingiu limite!");
                return false;
            }

            VendaDAO.salvarVenda(clienteId, produtoId, preco);
            VendaDAO.baixarEstoque(produtoId);

            return true;

        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
