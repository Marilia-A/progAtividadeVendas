package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import vendas.model.ProdutoModel;
import vendas.model.VendaModel;
import vendas.model.VendaProdutoModel;

public class VendaProdutoDAO {
    
    public boolean salvar(VendaProdutoModel vendaProduto, Connection conn) {
        String sql = "INSERT INTO venda_produto (id, venda_id, produto_id, quantidade, preco_unit) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, vendaProduto.getId());
            stmt.setInt(2, vendaProduto.getVenda().getId());
            stmt.setInt(3, vendaProduto.getProduto().getId());
            stmt.setInt(4, vendaProduto.getQuantidade());
            stmt.setDouble(5, vendaProduto.getPreco_unit());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(VendaProdutoModel vendaProduto, Connection conn) {
        String sql = "UPDATE venda_produto SET venda_id = ?, produto_id = ?, quantidade = ?, preco_unit = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, vendaProduto.getVenda().getId());
            stmt.setInt(2, vendaProduto.getProduto().getId());
            stmt.setInt(3, vendaProduto.getQuantidade());
            stmt.setDouble(4, vendaProduto.getPreco_unit());
            stmt.setInt(5, vendaProduto.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM venda_produto WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public VendaProdutoModel pesquisar(int id, Connection conn) {
        String sql = "SELECT vp.*, v.data_venda, p.nome as prod_nome FROM venda_produto vp " +
                    "JOIN venda v ON vp.venda_id = v.id " +
                    "JOIN produto p ON vp.produto_id = p.id WHERE vp.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                VendaModel venda = new VendaModel(rs.getInt("venda_id"), rs.getDate("data_venda"), 0, null, null);
                ProdutoModel produto = new ProdutoModel(rs.getInt("produto_id"), rs.getString("prod_nome"), 0, 0, 0, 0, null, null);
                return new VendaProdutoModel(
                    rs.getInt("id"),
                    venda,
                    produto,
                    rs.getInt("quantidade"),
                    rs.getDouble("preco_unit")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}