package services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoPostgres {

    private static final String URL = "jdbc:postgresql://localhost:5432/BancoProjeto";
    private static final String USER = "postgres";
    private static final String PASSWORD = "unisinos";

    public static Connection getConnection() {

        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            // System.out.println("Conectado ao PostgreSQL com sucesso!");
            return conn;

        } catch (SQLException e) {
            System.err.println("❌ Erro na conexão ao PostgreSQL:");
            System.err.println("Mensagem: " + e.getMessage());
            return null;
        }
    }
}
