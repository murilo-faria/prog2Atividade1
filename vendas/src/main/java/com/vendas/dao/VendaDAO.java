package com.vendas.dao;

import java.sql.*;

public class VendaDAO {

    public static int contarVendasCliente(int clienteId) throws Exception{
        Connection conn = Conexao.conectar();
        PreparedStatement ps = conn.prepareStatement(
            "SELECT COUNT(*) total FROM venda WHERE id_cliente=?"
        );
        ps.setInt(1, clienteId);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt("total");
    }

    public static void salvarVenda(int clienteId, int produtoId, double valor) throws Exception{
        Connection conn = Conexao.conectar();
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO venda (data_venda, valor_total, id_cliente, id_produto) VALUES (CURRENT_TIMESTAMP, ?, ?, ?)"
        );
        ps.setDouble(1, valor);
        ps.setInt(2, clienteId);
        ps.setInt(3, produtoId);
        ps.execute();
    }

    public static void baixarEstoque(int produtoId) throws Exception{
        Connection conn = Conexao.conectar();
        PreparedStatement ps = conn.prepareStatement(
            "UPDATE produto SET qtd_estoque = qtd_estoque - 1 WHERE id=?"
        );
        ps.setInt(1, produtoId);
        ps.execute();
    }
}
