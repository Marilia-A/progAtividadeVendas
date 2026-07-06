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

import vendas.controller.CompraController;
import vendas.controller.FormaPagamentoController;
import vendas.controller.FornecedorController;
import vendas.controller.ProdutoController;
import vendas.controller.TipoContaController;
import vendas.model.Compra;
import vendas.model.CompraProduto;
import vendas.model.FormaPagamento;
import vendas.model.Fornecedor;
import vendas.model.Produto;
import vendas.model.TipoConta;

public class TelaCompra extends JFrame {

    private final JComboBox<Fornecedor> comboFornecedor;
    private final JComboBox<FormaPagamento> comboFormaPagamento;
    private final JComboBox<TipoConta> comboTipoConta;

    private final JComboBox<Produto> comboProduto;
    private final JTextField txtQuantidade;
    private final JTextField txtValorUnitario;
    private final JButton btnAdicionarItem;

    private final JButton btnSalvarCompra;
    private final JTable tabelaItens;
    private final DefaultTableModel modeloTabelaItens;

    private final List<CompraProduto> itensCompra = new ArrayList<>();

    private final CompraController controller;
    private final FornecedorController fornecedorController;
    private final ProdutoController produtoController;
    private final FormaPagamentoController formaPagamentoController;
    private final TipoContaController tipoContaController;

    public TelaCompra() {
        setTitle("Tela Compra");
        setSize(700, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new CompraController();
        fornecedorController = new FornecedorController();
        produtoController = new ProdutoController();
        formaPagamentoController = new FormaPagamentoController();
        tipoContaController = new TipoContaController();

        JPanel painelTopo = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelTopo.add(new JLabel("Fornecedor:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboFornecedor = new JComboBox<>();
        painelTopo.add(comboFornecedor, gbc);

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
        painelTopo.add(new JLabel("Valor Unitario:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtValorUnitario = new JTextField();
        txtValorUnitario.setColumns(10);
        painelTopo.add(txtValorUnitario, gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.fill = GridBagConstraints.NONE;
        btnAdicionarItem = new JButton("Adicionar Item");
        painelTopo.add(btnAdicionarItem, gbc);

        modeloTabelaItens = new DefaultTableModel(new Object[] { "Produto", "Quantidade", "Valor Unitario" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaItens = new JTable(modeloTabelaItens);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvarCompra = new JButton("Salvar Compra");
        painelBotoes.add(btnSalvarCompra);

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelTopo, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaItens), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnAdicionarItem.addActionListener(e -> acaoAdicionarItem());
        btnSalvarCompra.addActionListener(e -> acaoSalvarCompra());

        carregarCombos();
    }

    private void carregarCombos() {
        comboFornecedor.removeAllItems();
        for (Fornecedor fornecedor : fornecedorController.listarTodos()) {
            comboFornecedor.addItem(fornecedor);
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
        double valorUnitario = parseDoubleSeguro(txtValorUnitario.getText());

        if (quantidade <= 0 || valorUnitario <= 0) {
            JOptionPane.showMessageDialog(this, "Informe quantidade e valor unitario validos.");
            return;
        }

        CompraProduto item = new CompraProduto();
        item.setProduto(produto);
        item.setQuantidade(quantidade);
        item.setValorUnitario(valorUnitario);
        itensCompra.add(item);

        modeloTabelaItens.addRow(new Object[] { produto.getNome(), quantidade, valorUnitario });

        txtQuantidade.setText("");
        txtValorUnitario.setText("");
    }

    private void acaoSalvarCompra() {
        Fornecedor fornecedor = (Fornecedor) comboFornecedor.getSelectedItem();
        FormaPagamento formaPagamento = (FormaPagamento) comboFormaPagamento.getSelectedItem();
        TipoConta tipoConta = (TipoConta) comboTipoConta.getSelectedItem();

        if (fornecedor == null || formaPagamento == null || tipoConta == null) {
            JOptionPane.showMessageDialog(this, "Selecione fornecedor, forma de pagamento e tipo de conta.");
            return;
        }

        if (itensCompra.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Adicione ao menos um item.");
            return;
        }

        Compra compra = new Compra();
        compra.setFornecedor(fornecedor);
        compra.setDataCompra(new Date());
        compra.setItens(new ArrayList<>(itensCompra));

        boolean sucesso = controller.salvar(compra, formaPagamento, tipoConta);
        if (sucesso) {
            JOptionPane.showMessageDialog(this, "Compra salva com sucesso!");
            itensCompra.clear();
            modeloTabelaItens.setRowCount(0);
            carregarCombos();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar compra.");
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