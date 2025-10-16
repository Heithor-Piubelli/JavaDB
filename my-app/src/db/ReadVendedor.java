package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReadVendedor {
    public void listar() {
        String sql = "SELECT * FROM vendedor";

        try (Connection conn = Db.getConexao();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) { // usado quando queremos receber dados (SELECT)

            while (rs.next()) {// passaa de linha em linha
                int id_vendedor = rs.getInt("id_vendedor");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                String senha = rs.getString("senha");
                System.out.println(id_vendedor + " - " + nome + " - " + email + " - " + senha);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            Db.closeConnection();
        }
    }
}
