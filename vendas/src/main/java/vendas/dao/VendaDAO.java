package vendas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import vendas.model.ClienteModel;
import vendas.model.VendaModel;
import vendas.model.VendaProdutoModel;

public class VendaDAO {
    
    public boolean salvar(VendaModel venda, Connection conn) {
        String sql = "INSERT INTO venda (id, data_venda, valor_total, cliente_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, venda.getId());
            stmt.setDate(2, new java.sql.Date(venda.getData_venda().getTime()));
            stmt.setDouble(3, venda.getValor_total());
            stmt.setInt(4, venda.getCliente().getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean alterar(VendaModel venda, Connection conn) {
        String sql = "UPDATE venda SET data_venda = ?, valor_total = ?, cliente_id = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(venda.getData_venda().getTime()));
            stmt.setDouble(2, venda.getValor_total());
            stmt.setInt(3, venda.getCliente().getId());
            stmt.setInt(4, venda.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id, Connection conn) {
        String sql = "DELETE FROM venda WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public VendaModel pesquisar(int id, Connection conn) {
        String sql = "SELECT v.*, c.nome as nome_cliente FROM venda v JOIN cliente c ON v.cliente_id = c.id WHERE v.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                ClienteModel cliente = new ClienteModel(
                    rs.getInt("cliente_id"), 
                    rs.getString("nome_cliente"), 
                    "", "", "", ""
                );
                List<VendaProdutoModel> itens = new ArrayList<>(); // Lazy loading
                return new VendaModel(
                    rs.getInt("id"),
                    rs.getDate("data_venda"),
                    rs.getDouble("valor_total"),
                    itens,
                    cliente
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
