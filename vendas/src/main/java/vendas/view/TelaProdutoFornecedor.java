package vendas.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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

import vendas.controller.FornecedorController;
import vendas.controller.ProdutoController;
import vendas.controller.ProdutoFornecedorController;
import vendas.model.Fornecedor;
import vendas.model.Produto;
import vendas.model.ProdutoFornecedor;

public class TelaProdutoFornecedor extends JFrame {

    private final JTextField txtId;
    private final JComboBox<Produto> comboProduto;
    private final JComboBox<Fornecedor> comboFornecedor;

    private final JButton btnSalvar;
    private final JButton btnExcluir;
    private final JButton btnPesquisar;
    private final JTable tabelaVinculos;
    private final DefaultTableModel modeloTabela;
    private final ProdutoFornecedorController controller;
    private final ProdutoController produtoController;
    private final FornecedorController fornecedorController;

    public TelaProdutoFornecedor() {
        setTitle("Tela Produto x Fornecedor");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new ProdutoFornecedorController();
        produtoController = new ProdutoController();
        fornecedorController = new FornecedorController();

        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCampos.add(new JLabel("Id:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtId = new JTextField();
        txtId.setColumns(22);
        painelCampos.add(txtId, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Produto:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboProduto = new JComboBox<>();
        painelCampos.add(comboProduto, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Fornecedor:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboFornecedor = new JComboBox<>();
        painelCampos.add(comboFornecedor, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnPesquisar);

        modeloTabela = new DefaultTableModel(new Object[] { "Id", "Produto", "Fornecedor" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaVinculos = new JTable(modeloTabela);
        tabelaVinculos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int linha = tabelaVinculos.getSelectedRow();
                    if (linha >= 0) {
                        txtId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
                    }
                }
            }
        });

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelCampos, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaVinculos), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnPesquisar.addActionListener(e -> acaoPesquisar());

        carregarCombos();
        carregarTabelaVinculos();
    }

    private void carregarCombos() {
        comboProduto.removeAllItems();
        for (Produto produto : produtoController.listarTodos()) {
            comboProduto.addItem(produto);
        }

        comboFornecedor.removeAllItems();
        for (Fornecedor fornecedor : fornecedorController.listarTodos()) {
            comboFornecedor.addItem(fornecedor);
        }
    }

    private void acaoSalvar() {
        Produto produto = (Produto) comboProduto.getSelectedItem();
        Fornecedor fornecedor = (Fornecedor) comboFornecedor.getSelectedItem();

        if (produto == null || fornecedor == null) {
            JOptionPane.showMessageDialog(this, "Selecione produto e fornecedor.");
            return;
        }

        ProdutoFornecedor vinculo = new ProdutoFornecedor();
        vinculo.setProduto(produto);
        vinculo.setFornecedor(fornecedor);

        boolean sucesso = controller.salvar(vinculo);
        if (sucesso) {
            carregarTabelaVinculos();
            JOptionPane.showMessageDialog(this, "Vinculo salvo com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar vinculo.");
        }
    }

    private void acaoExcluir() {
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este vinculo?",
                "Confirmar exclusao",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        ProdutoFornecedor vinculo = controller.buscarPorId(Integer.parseInt(txtId.getText()));
        if (vinculo == null) {
            JOptionPane.showMessageDialog(this, "Vinculo nao encontrado.");
            return;
        }

        boolean sucesso = controller.excluir(vinculo);
        if (sucesso) {
            txtId.setText("");
            carregarTabelaVinculos();
            JOptionPane.showMessageDialog(this, "Vinculo excluido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao excluir vinculo.");
        }
    }

    private void acaoPesquisar() {
        String idTexto = txtId.getText().trim();

        if (!idTexto.isEmpty()) {
            ProdutoFornecedor vinculo = controller.buscarPorId(Integer.parseInt(idTexto));
            if (vinculo != null) {
                comboProduto.setSelectedItem(vinculo.getProduto());
                comboFornecedor.setSelectedItem(vinculo.getFornecedor());
                JOptionPane.showMessageDialog(this, "Vinculo encontrado!");
            } else {
                JOptionPane.showMessageDialog(this, "Vinculo nao encontrado.");
            }
            return;
        }

        carregarTabelaVinculos();
    }

    private void carregarTabelaVinculos() {
        modeloTabela.setRowCount(0);
        for (ProdutoFornecedor vinculo : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] {
                    vinculo.getId(),
                    vinculo.getProduto() != null ? vinculo.getProduto().getNome() : "",
                    vinculo.getFornecedor() != null ? vinculo.getFornecedor().getNomeFantasia() : ""
            });
        }
    }

}