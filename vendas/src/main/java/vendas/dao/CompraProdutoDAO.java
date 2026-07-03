package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import vendas.model.CompraModel;
import vendas.model.CompraProdutoModel;
import vendas.model.ProdutoFornecedorModel;
import vendas.model.ProdutoModel;

public class CompraProdutoDAO {
    
    public boolean salvar(CompraProdutoModel cp, Connection conn) {
        String sql = "INSERT INTO compra_produto (id, compra_id, produto_id) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cp.getId());
            stmt.setInt(2, cp.getCompra().getId());
            stmt.setInt(3, cp.getProduto().getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(CompraProdutoModel cp, Connection conn) {
        String sql = "UPDATE compra_produto SET compra_id = ?, produto_id = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cp.getCompra().getId());
            stmt.setInt(2, cp.getProduto().getId());
            stmt.setInt(3, cp.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM compra_produto WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public CompraProdutoModel pesquisar(int id, Connection conn) {
        String sql = "SELECT cp.*, c.data_compra, p.nome as prod_nome FROM compra_produto cp " +
                    "JOIN compra c ON cp.compra_id = c.id " +
                    "JOIN produto p ON cp.produto_id = p.id WHERE cp.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                CompraModel compra = new CompraModel(rs.getInt("compra_id"), rs.getDate("data_compra"), 0);
                ProdutoModel produto = new ProdutoModel(rs.getInt("produto_id"), rs.getString("prod_nome"), 0, 0, 0, 0, null, null);
                List<ProdutoFornecedorModel> fornecedores = new ArrayList<>(); // Lazy loading
                return new CompraProdutoModel(
                    rs.getInt("id"),
                    compra,
                    produto,
                    fornecedores
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

