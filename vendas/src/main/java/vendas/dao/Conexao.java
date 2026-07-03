package vendas.dao;

import java.io.InputStream;
import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import vendas.model.Categoria;
import vendas.model.Cliente;
import vendas.model.Compra;
import vendas.model.CompraProduto;
import vendas.model.Financeiro;
import vendas.model.FinanceiroParcela;
import vendas.model.FormaPagamento;
import vendas.model.Fornecedor;
import vendas.model.Produto;
import vendas.model.ProdutoFornecedor;
import vendas.model.TipoConta;
import vendas.model.Usuario;
import vendas.model.Venda;
import vendas.model.VendaProduto;

public class Conexao {

    private static final SessionFactory SESSION_FACTORY = criarSessao();

    private static SessionFactory criarSessao() {
        try {
            Properties propriedades = new Properties();
            InputStream inputStream = Conexao.class.getClassLoader().getResourceAsStream("hibernate.properties");

            if (inputStream == null) {
                throw new RuntimeException("Arquivo hibernate.properties nao encontrado.");
            }

            propriedades.load(inputStream);

            Configuration configuration = new Configuration();
            configuration.setProperties(propriedades);

            configuration.addAnnotatedClass(Categoria.class);
            configuration.addAnnotatedClass(Cliente.class);
            configuration.addAnnotatedClass(Produto.class);
            configuration.addAnnotatedClass(Fornecedor.class);
            configuration.addAnnotatedClass(ProdutoFornecedor.class);
            configuration.addAnnotatedClass(Compra.class);
            configuration.addAnnotatedClass(CompraProduto.class);
            configuration.addAnnotatedClass(Venda.class);
            configuration.addAnnotatedClass(VendaProduto.class);
            configuration.addAnnotatedClass(FormaPagamento.class);
            configuration.addAnnotatedClass(TipoConta.class);
            configuration.addAnnotatedClass(Financeiro.class);
            configuration.addAnnotatedClass(FinanceiroParcela.class);
            configuration.addAnnotatedClass(Usuario.class);

            return configuration.buildSessionFactory();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao configurar Hibernate", e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

}