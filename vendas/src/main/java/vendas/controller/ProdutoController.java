package vendas.controller;

import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.ProdutoDAO;
import vendas.model.Produto;

public class ProdutoController {

    private static final Logger logger = Logger.getLogger(ProdutoController.class);
    private final ProdutoDAO dao = new ProdutoDAO();

    public boolean salvar(Produto produto) {
        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            logger.warn("Tentativa de salvar produto sem nome");
            return false;
        }
        if (produto.getCategoria() == null) {
            logger.warn("Tentativa de salvar produto sem categoria: " + produto.getNome());
            return false;
        }
        return dao.salvar(produto);
    }

    public boolean alterar(Produto produto) {
        return dao.alterar(produto);
    }

    public boolean excluir(Produto produto) {
        return dao.excluir(produto);
    }

    public Produto buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Produto> listarTodos() {
        return dao.listarTodos();
    }

    public boolean validarEstoqueSuficiente(Produto produto, double quantidade) {
        boolean suficiente = produto.getQtdeEstoque() >= quantidade;
        if (!suficiente) {
            logger.warn("Estoque insuficiente para produto " + produto.getNome()
                    + ": disponivel=" + produto.getQtdeEstoque() + ", solicitado=" + quantidade);
        }
        return suficiente;
    }

    public void atualizarAposVenda(Produto produto, double quantidade, double valorUnitarioVenda) {
        produto.setQtdeEstoque(produto.getQtdeEstoque() - quantidade);
        produto.setValorUltimaVenda(valorUnitarioVenda);
        dao.alterar(produto);
        logger.info("Produto atualizado apos venda: " + produto.getNome()
                + ", novoEstoque=" + produto.getQtdeEstoque());
    }

    public void atualizarAposCompra(Produto produto, double quantidade, double valorUnitarioCompra) {
        double estoqueAnterior = produto.getQtdeEstoque();
        double precoMedioAnterior = produto.getPrecoMedio();

        double novoEstoque = estoqueAnterior + quantidade;
        double novoPrecoMedio;
        if (estoqueAnterior <= 0) {
            novoPrecoMedio = valorUnitarioCompra;
        } else {
            novoPrecoMedio = ((precoMedioAnterior * estoqueAnterior) + (valorUnitarioCompra * quantidade)) / novoEstoque;
        }

        produto.setQtdeEstoque(novoEstoque);
        produto.setValorUltimaCompra(valorUnitarioCompra);
        produto.setPrecoMedio(novoPrecoMedio);
        dao.alterar(produto);
        logger.info("Produto atualizado apos compra: " + produto.getNome()
                + ", novoEstoque=" + novoEstoque + ", novoPrecoMedio=" + novoPrecoMedio);
    }
}