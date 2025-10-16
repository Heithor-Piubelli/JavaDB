package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeletVendedor {
    public void deletar(int id_vendedor) {
        String sql = "DELETE FROM vendedor WHERE id_vendedor = ?";

        try (Connection conn = Db.getConexao();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id_vendedor);
            stmt.executeUpdate();

            System.out.println("🗑️ Usuário deletado!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
