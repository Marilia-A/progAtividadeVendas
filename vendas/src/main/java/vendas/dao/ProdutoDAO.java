package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import vendas.model.CategoriaModel;
import vendas.model.ProdutoFornecedorModel;
import vendas.model.ProdutoModel;

public class ProdutoDAO {
    
    public boolean salvar(ProdutoModel produto, Connection conn) {
        String sql = "INSERT INTO produto (id, nome, preco_medio, qtde_estoque, valor_ultima_compra, valor_ultima_venda, categoria_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, produto.getId());
            stmt.setString(2, produto.getNome());
            stmt.setDouble(3, produto.getPreco_medio());
            stmt.setDouble(4, produto.getQtde_estoque());
            stmt.setDouble(5, produto.getValor_ultima_compra());
            stmt.setDouble(6, produto.getValor_ultima_venda());
            stmt.setInt(7, produto.getCategoria().getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(ProdutoModel produto, Connection conn) {
        String sql = "UPDATE produto SET nome = ?, preco_medio = ?, qtde_estoque = ?, valor_ultima_compra = ?, valor_ultima_venda = ?, categoria_id = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco_medio());
            stmt.setDouble(3, produto.getQtde_estoque());
            stmt.setDouble(4, produto.getValor_ultima_compra());
            stmt.setDouble(5, produto.getValor_ultima_venda());
            stmt.setInt(6, produto.getCategoria().getId());
            stmt.setInt(7, produto.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM produto WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ProdutoModel pesquisar(int id, Connection conn) {
        String sql = "SELECT p.*, c.nome as cat_nome FROM produto p JOIN categoria c ON p.categoria_id = c.id WHERE p.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                CategoriaModel categoria = new CategoriaModel(rs.getInt("categoria_id"), rs.getString("cat_nome"));
                List<ProdutoFornecedorModel> fornecedores = new ArrayList<>(); // Carregamento lazy
                return new ProdutoModel(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getDouble("preco_medio"),
                    rs.getDouble("qtde_estoque"),
                    rs.getDouble("valor_ultima_compra"),
                    rs.getDouble("valor_ultima_venda"),
                    categoria,
                    fornecedores
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}