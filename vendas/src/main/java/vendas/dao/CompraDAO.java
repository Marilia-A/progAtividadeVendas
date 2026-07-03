package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import vendas.model.CompraModel;

public class CompraDAO {
    
    public boolean salvar(CompraModel compra, Connection conn) {
        String sql = "INSERT INTO compra (id, data_compra, valor_total) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, compra.getId());
            stmt.setDate(2, new java.sql.Date(compra.getData_compra().getTime()));
            stmt.setDouble(3, compra.getValor_total());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(CompraModel compra, Connection conn) {
        String sql = "UPDATE compra SET data_compra = ?, valor_total = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(compra.getData_compra().getTime()));
            stmt.setDouble(2, compra.getValor_total());
            stmt.setInt(3, compra.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM compra WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public CompraModel pesquisar(int id, Connection conn) {
        String sql = "SELECT * FROM compra WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new CompraModel(
                    rs.getInt("id"),
                    rs.getDate("data_compra"),
                    rs.getDouble("valor_total")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}