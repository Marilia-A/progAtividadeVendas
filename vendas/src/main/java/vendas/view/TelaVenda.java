package vendas.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import vendas.controller.ClienteController;
import vendas.controller.FormaPagamentoController;
import vendas.controller.ProdutoController;
import vendas.controller.TipoContaController;
import vendas.controller.VendaController;
import vendas.model.Cliente;
import vendas.model.FormaPagamento;
import vendas.model.Produto;
import vendas.model.TipoConta;
import vendas.model.Venda;
import vendas.model.VendaProduto;

public class TelaVenda extends JFrame {

    private final JComboBox<Cliente> comboCliente;
    private final JComboBox<FormaPagamento> comboFormaPagamento;
    private final JComboBox<TipoConta> comboTipoConta;

    private final JComboBox<Produto> comboProduto;
    private final JTextField txtQuantidade;
    private final JTextField txtPrecoUnitario;
    private final JButton btnAdicionarItem;

    private final JButton btnSalvarVenda;
    private final JTable tabelaItens;
    private final DefaultTableModel modeloTabelaItens;

    private final List<VendaProduto> itensVenda = new ArrayList<>();

    private final VendaController controller;
    private final ClienteController clienteController;
    private final ProdutoController produtoController;
    private final FormaPagamentoController formaPagamentoController;
    private final TipoContaController tipoContaController;

    public TelaVenda() {
        setTitle("Tela Venda");
        setSize(700, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new VendaController();
        clienteController = new ClienteController();
        produtoController = new ProdutoController();
        formaPagamentoController = new FormaPagamentoController();
        tipoContaController = new TipoContaController();

        JPanel painelTopo = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelTopo.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboCliente = new JComboBox<>();
        painelTopo.add(comboCliente, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelTopo.add(new JLabel("Forma Pagamento:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboFormaPagamento = new JComboBox<>();
        painelTopo.add(comboFormaPagamento, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelTopo.add(new JLabel("Tipo Conta:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboTipoConta = new JComboBox<>();
        painelTopo.add(comboTipoConta, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelTopo.add(new JLabel("Produto:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboProduto = new JComboBox<>();
        painelTopo.add(comboProduto, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelTopo.add(new JLabel("Quantidade:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtQuantidade = new JTextField();
        txtQuantidade.setColumns(10);
        painelTopo.add(txtQuantidade, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelTopo.add(new JLabel("Preco Unitario:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtPrecoUnitario = new JTextField();
        txtPrecoUnitario.setColumns(10);
        painelTopo.add(txtPrecoUnitario, gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        btnAdicionarItem = new JButton("Adicionar Item");
        painelTopo.add(btnAdicionarItem, gbc);

        modeloTabelaItens = new DefaultTableModel(new Object[] { "Produto", "Quantidade", "Preco Unitario" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaItens = new JTable(modeloTabelaItens);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvarVenda = new JButton("Salvar Venda");
        painelBotoes.add(btnSalvarVenda);

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaItens), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnAdicionarItem.addActionListener(e -> acaoAdicionarItem());
        btnSalvarVenda.addActionListener(e -> acaoSalvarVenda());

        carregarCombos();
    }

    private void carregarCombos() {
        comboCliente.removeAllItems();
        for (Cliente cliente : clienteController.listarTodos()) {
            comboCliente.addItem(cliente);
        }

        comboFormaPagamento.removeAllItems();
        for (FormaPagamento forma : formaPagamentoController.listarTodos()) {
            comboFormaPagamento.addItem(forma);
        }

        comboTipoConta.removeAllItems();
        for (TipoConta tipoConta : tipoContaController.listarTodos()) {
            comboTipoConta.addItem(tipoConta);
        }

        comboProduto.removeAllItems();
        for (Produto produto : produtoController.listarTodos()) {
            comboProduto.addItem(produto);
        }
    }

    private void acaoAdicionarItem() {
        Produto produto = (Produto) comboProduto.getSelectedItem();
        if (produto == null) {
            JOptionPane.showMessageDialog(this, "Selecione um produto.");
            return;
        }

        double quantidade = parseDoubleSeguro(txtQuantidade.getText());
        double precoUnitario = parseDoubleSeguro(txtPrecoUnitario.getText());

        if (quantidade <= 0 || precoUnitario <= 0) {
            JOptionPane.showMessageDialog(this, "Informe quantidade e preco unitario validos.");
            return;
        }

        VendaProduto item = new VendaProduto();
        item.setProduto(produto);
        item.setQuantidade(quantidade);
        item.setPrecoUnitario(precoUnitario);
        itensVenda.add(item);

        modeloTabelaItens.addRow(new Object[] { produto.getNome(), quantidade, precoUnitario });

        txtQuantidade.setText("");
        txtPrecoUnitario.setText("");
    }

    private void acaoSalvarVenda() {
        Cliente cliente = (Cliente) comboCliente.getSelectedItem();
        FormaPagamento formaPagamento = (FormaPagamento) comboFormaPagamento.getSelectedItem();
        TipoConta tipoConta = (TipoConta) comboTipoConta.getSelectedItem();

        if (cliente == null || formaPagamento == null || tipoConta == null) {
            JOptionPane.showMessageDialog(this, "Selecione cliente, forma de pagamento e tipo de conta.");
            return;
        }

        if (itensVenda.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Adicione ao menos um item.");
            return;
        }

        Venda venda = new Venda();
        venda.setCliente(cliente);
        venda.setDataVenda(new Date());
        venda.setItens(new ArrayList<>(itensVenda));

        boolean sucesso = controller.salvar(venda, formaPagamento, tipoConta);
        if (sucesso) {
            JOptionPane.showMessageDialog(this, "Venda salva com sucesso!");
            itensVenda.clear();
            modeloTabelaItens.setRowCount(0);
            carregarCombos();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar venda. Verifique estoque disponivel ou limite de 3 vendas mensais por CPF.");
        }
    }

    private double parseDoubleSeguro(String texto) {
        try {
            return Double.parseDouble(texto.trim());
        } catch (Exception e) {
            return 0;
        }
    }

}