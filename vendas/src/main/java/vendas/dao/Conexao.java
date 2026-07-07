package vendas.dao;

import java.io.InputStream;
import java.util.Properties;

import org.apache.log4j.Logger;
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

    private static final Logger logger = Logger.getLogger(Conexao.class);
    private static final SessionFactory SESSION_FACTORY = criarSessao();

    private static SessionFactory criarSessao() {
        try {
            logger.info("Iniciando configuracao do Hibernate");

            Properties propriedades = new Properties();
            InputStream inputStream = Conexao.class.getClassLoader().getResourceAsStream("hibernate.properties");

            if (inputStream == null) {
                logger.error("Arquivo hibernate.properties nao encontrado");
                throw new RuntimeException("Arquivo hibernate.properties nao encontrado.");
            }

            propriedades.load(inputStream);
            logger.info("Arquivo hibernate.properties carregado com sucesso");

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

            SessionFactory sessionFactory = configuration.buildSessionFactory();
            logger.info("SessionFactory criada com sucesso");
            return sessionFactory;
        } catch (Exception e) {
            logger.error("Erro ao configurar Hibernate", e);
            throw new RuntimeException("Erro ao configurar Hibernate", e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static boolean testarConexao() {
        try (var session = SESSION_FACTORY.openSession()) {
            boolean conectado = session.isConnected();
            if (conectado) {
                logger.info("Teste de conexao com banco: sucesso");
            } else {
                logger.warn("Teste de conexao com banco: sessao nao conectada");
            }
            return conectado;
        } catch (Exception e) {
            logger.error("Falha no teste de conexao com banco", e);
            return false;
        }
    }

}