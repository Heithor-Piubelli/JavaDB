package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    private static final String url = "jdbc:mysql://localhost:3306/java";
    private static final String user = "root";
    private static final String password = "";

    private static Connection conn;

    public static Connection getConexao() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Conectado ao banco de dados!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Erro ao conectar ao banco de dados!");
            e.printStackTrace();
        }
        return conn;
    }

    public static void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("🔒 Conexão encerrada com sucesso!");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
