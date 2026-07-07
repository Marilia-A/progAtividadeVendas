package vendas.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("SisCom - Sistema Comercial");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JMenuBar menuBar = new JMenuBar();

        JMenu menuCadastros = new JMenu("Cadastros");
        adicionarItem(menuCadastros, "Categoria", e -> new TelaCategoria().setVisible(true));
        adicionarItem(menuCadastros, "Cliente", e -> new TelaCliente().setVisible(true));
        adicionarItem(menuCadastros, "Fornecedor", e -> new TelaFornecedor().setVisible(true));
        adicionarItem(menuCadastros, "Produto", e -> new TelaProduto().setVisible(true));
        adicionarItem(menuCadastros, "Produto x Fornecedor", e -> new TelaProdutoFornecedor().setVisible(true));
        adicionarItem(menuCadastros, "Forma de Pagamento", e -> new TelaFormaPagamento().setVisible(true));
        adicionarItem(menuCadastros, "Tipo de Conta", e -> new TelaTipoConta().setVisible(true));
        adicionarItem(menuCadastros, "Usuario", e -> new TelaUsuario().setVisible(true));

        JMenu menuMovimentacoes = new JMenu("Movimentacoes");
        adicionarItem(menuMovimentacoes, "Compra", e -> new TelaCompra().setVisible(true));
        adicionarItem(menuMovimentacoes, "Venda", e -> new TelaVenda().setVisible(true));
        adicionarItem(menuMovimentacoes, "Contas a Pagar/Receber", e -> new TelaContas().setVisible(true));

        JMenu menuRelatorios = new JMenu("Relatorios");
        adicionarItem(menuRelatorios, "Vendas", e -> new TelaRelatorioVendas().setVisible(true));
        adicionarItem(menuRelatorios, "Compras", e -> new TelaRelatorioCompras().setVisible(true));
        adicionarItem(menuRelatorios, "Contas", e -> new TelaRelatorioContas().setVisible(true));

        JMenu menuSistema = new JMenu("Sistema");
        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e -> dispose());
        menuSistema.add(itemSair);

        menuBar.add(menuCadastros);
        menuBar.add(menuMovimentacoes);
        menuBar.add(menuRelatorios);
        menuBar.add(menuSistema);
        setJMenuBar(menuBar);

        JLabel titulo = new JLabel("SisCom - Sistema Comercial", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));

        JPanel painelBotoes = new JPanel(new GridLayout(4, 3, 10, 10));
        painelBotoes.add(criarBotao("Categoria", e -> new TelaCategoria().setVisible(true)));
        painelBotoes.add(criarBotao("Cliente", e -> new TelaCliente().setVisible(true)));
        painelBotoes.add(criarBotao("Fornecedor", e -> new TelaFornecedor().setVisible(true)));
        painelBotoes.add(criarBotao("Produto", e -> new TelaProduto().setVisible(true)));
        painelBotoes.add(criarBotao("Produto x Fornecedor", e -> new TelaProdutoFornecedor().setVisible(true)));
        painelBotoes.add(criarBotao("Forma Pagamento", e -> new TelaFormaPagamento().setVisible(true)));
        painelBotoes.add(criarBotao("Tipo Conta", e -> new TelaTipoConta().setVisible(true)));
        painelBotoes.add(criarBotao("Usuario", e -> new TelaUsuario().setVisible(true)));
        painelBotoes.add(criarBotao("Compra", e -> new TelaCompra().setVisible(true)));
        painelBotoes.add(criarBotao("Venda", e -> new TelaVenda().setVisible(true)));
        painelBotoes.add(criarBotao("Contas", e -> new TelaContas().setVisible(true)));
        painelBotoes.add(criarBotao("Sair", e -> dispose()));

        add(titulo, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
    }

    private void adicionarItem(JMenu menu, String texto, java.awt.event.ActionListener acao) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(acao);
        menu.add(item);
    }

    private JButton criarBotao(String texto, java.awt.event.ActionListener acao) {
        JButton botao = new JButton(texto);
        botao.addActionListener(acao);
        return botao;
    }

}
