package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CreateVendedor {
    public void inserir(String nome, String email, String senha) {
        // SQL com "?" que serão substituídos pelos valores
        String sql = "INSERT INTO vendedor (nome, email, senha) VALUES (?, ?, ?)";

        // try-with-resources: cria resources que serão fechados automaticamente
        try (Connection conn = Db.getConexao();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            // macaco: primeiro ? -> nome
            stmt.setString(1, nome);

            // macaco: segundo ? -> email
            stmt.setString(2, email);

            // macaco: terceiro ? -> senha
            stmt.setString(3, senha);

            // executa o INSERT no banco
            int linhas = stmt.executeUpdate();

            if (linhas > 0) {
                System.out.println("✅ Usuário inserido com sucesso!");
            } else {
                System.out.println("⚠️ Nenhuma linha inserida.");
            }

        } catch (SQLException e) {
            // se der problema com o banco, mostra o erro
            System.out.println("❌ Erro ao inserir usuário!");
            e.printStackTrace();
        }
        // sem finally: try-with-resources já fechou stmt e conn
    }
}
