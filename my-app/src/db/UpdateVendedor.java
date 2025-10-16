package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdateVendedor {

    public void atualizar(int id_vendedor, String nome) {
        String sql = "UPDATE vendedor SET nome = ? WHERE id_vendedor = ?";

        try (Connection conn = Db.getConexao();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            //A ordem dos set...() precisa seguir a ordem das interrogações (?) no SQL:
            stmt.setString(1, nome);
            stmt.setInt(2, id_vendedor);
            stmt.executeUpdate();

            System.out.println("✅ Usuário atualizado!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
