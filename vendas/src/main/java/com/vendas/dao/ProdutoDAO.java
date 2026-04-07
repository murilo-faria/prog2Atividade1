package com.vendas.dao;

import java.sql.*;

public class ProdutoDAO {

    public static ResultSet buscarProduto(int id) throws Exception{
        Connection conn = Conexao.conectar();
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM produto WHERE id=?"
        );
        ps.setInt(1, id);
        return ps.executeQuery();
    }
}
