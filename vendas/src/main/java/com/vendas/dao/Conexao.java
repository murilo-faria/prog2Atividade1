package com.vendas.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    public static Connection conectar() throws Exception {
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/vendas_prog2_murilo",
            "postgres",
            "postgres"
        );
    }
}
