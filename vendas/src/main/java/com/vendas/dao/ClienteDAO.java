package com.vendas.dao;

import java.sql.*;

public class ClienteDAO {

    public static String buscarNome(int id) throws Exception {
        Connection conn = Conexao.conectar();

        PreparedStatement ps = conn.prepareStatement(
            "SELECT nome FROM cliente WHERE id = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            return rs.getString("nome");
        }

        return "Cliente desconhecido";
    }
}
