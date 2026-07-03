package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import vendas.model.FornecedorModel;
import vendas.model.ProdutoFornecedorModel;
import vendas.model.ProdutoModel;

public class ProdutoFornecedorDAO {
    
    public boolean salvar(ProdutoFornecedorModel pf, Connection conn) {
        String sql = "INSERT INTO produto_fornecedor (id, fornecedor_id, produto_id) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, pf.getId());
            stmt.setInt(2, pf.getFornecedor().getId());
            stmt.setInt(3, pf.getProduto().getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(ProdutoFornecedorModel pf, Connection conn) {
        String sql = "UPDATE produto_fornecedor SET fornecedor_id = ?, produto_id = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, pf.getFornecedor().getId());
            stmt.setInt(2, pf.getProduto().getId());
            stmt.setInt(3, pf.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM produto_fornecedor WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ProdutoFornecedorModel pesquisar(int id, Connection conn) {
        String sql = "SELECT pf.*, f.nome_fantasia, p.nome as prod_nome FROM produto_fornecedor pf " +
                    "JOIN fornecedor f ON pf.fornecedor_id = f.id " +
                    "JOIN produto p ON pf.produto_id = p.id WHERE pf.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                FornecedorModel fornecedor = new FornecedorModel(rs.getInt("fornecedor_id"), rs.getString("nome_fantasia"), "", "");
                ProdutoModel produto = new ProdutoModel(rs.getInt("produto_id"), rs.getString("prod_nome"), 0, 0, 0, 0, null, null);
                return new ProdutoFornecedorModel(rs.getInt("id"), fornecedor, produto);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}