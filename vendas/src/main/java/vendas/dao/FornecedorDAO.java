package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import vendas.model.FornecedorModel;

public class FornecedorDAO {
    
    public boolean salvar(FornecedorModel fornecedor, Connection conn) {
        String sql = "INSERT INTO fornecedor (id, nome_fantasia, razao_social, cnpj) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, fornecedor.getId());
            stmt.setString(2, fornecedor.getNome_fantasia());
            stmt.setString(3, fornecedor.getRazao_social());
            stmt.setString(4, fornecedor.getCnpj());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(FornecedorModel fornecedor, Connection conn) {
        String sql = "UPDATE fornecedor SET nome_fantasia = ?, razao_social = ?, cnpj = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fornecedor.getNome_fantasia());
            stmt.setString(2, fornecedor.getRazao_social());
            stmt.setString(3, fornecedor.getCnpj());
            stmt.setInt(4, fornecedor.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM fornecedor WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public FornecedorModel pesquisar(int id, Connection conn) {
        String sql = "SELECT * FROM fornecedor WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new FornecedorModel(
                    rs.getInt("id"),
                    rs.getString("nome_fantasia"),
                    rs.getString("razao_social"),
                    rs.getString("cnpj")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}