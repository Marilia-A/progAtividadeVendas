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

import vendas.controller.CategoriaController;
import vendas.controller.ProdutoController;
import vendas.model.Categoria;
import vendas.model.Produto;

public class TelaProduto extends JFrame {

    private final JTextField txtId;
    private final JTextField txtNome;
    private final JTextField txtPrecoMedio;
    private final JTextField txtQtdeEstoque;
    private final JTextField txtValorUltimaCompra;
    private final JTextField txtValorUltimaVenda;
    private final JComboBox<Categoria> comboCategoria;

    private final JButton btnSalvar;
    private final JButton btnAlterar;
    private final JButton btnExcluir;
    private final JButton btnPesquisar;
    private final JTable tabelaProdutos;
    private final DefaultTableModel modeloTabela;
    private final ProdutoController controller;
    private final CategoriaController categoriaController;

    public TelaProduto() {
        setTitle("Tela Produto");
        setSize(650, 460);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new ProdutoController();
        categoriaController = new CategoriaController();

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
        painelCampos.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtNome = new JTextField();
        txtNome.setColumns(22);
        painelCampos.add(txtNome, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Categoria:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        comboCategoria = new JComboBox<>();
        painelCampos.add(comboCategoria, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Preco Medio:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtPrecoMedio = new JTextField();
        txtPrecoMedio.setColumns(22);
        painelCampos.add(txtPrecoMedio, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Qtde Estoque:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtQtdeEstoque = new JTextField();
        txtQtdeEstoque.setColumns(22);
        painelCampos.add(txtQtdeEstoque, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Valor Ultima Compra:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtValorUltimaCompra = new JTextField();
        txtValorUltimaCompra.setColumns(22);
        painelCampos.add(txtValorUltimaCompra, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Valor Ultima Venda:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtValorUltimaVenda = new JTextField();
        txtValorUltimaVenda.setColumns(22);
        painelCampos.add(txtValorUltimaVenda, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvar = new JButton("Salvar");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnPesquisar);

        modeloTabela = new DefaultTableModel(new Object[] {
                "Id", "Nome", "Categoria", "Preco Medio", "Qtde Estoque", "Ult. Compra", "Ult. Venda"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaProdutos = new JTable(modeloTabela);
        tabelaProdutos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int linha = tabelaProdutos.getSelectedRow();
                    if (linha >= 0) {
                        int id = (int) modeloTabela.getValueAt(linha, 0);
                        Produto produto = controller.buscarPorId(id);
                        preencherCampos(produto);
                    }
                }
            }
        });

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelCampos, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaProdutos), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnPesquisar.addActionListener(e -> acaoPesquisar());

        carregarComboCategorias();
        carregarTabelaProdutos();
    }

    private void carregarComboCategorias() {
        comboCategoria.removeAllItems();
        for (Categoria categoria : categoriaController.listarTodos()) {
            comboCategoria.addItem(categoria);
        }
    }

    private void acaoSalvar() {
        Categoria categoria = (Categoria) comboCategoria.getSelectedItem();
        if (categoria == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma categoria.");
            return;
        }

        Produto produto = new Produto();
        produto.setNome(txtNome.getText());
        produto.setCategoria(categoria);
        produto.setPrecoMedio(parseDoubleSeguro(txtPrecoMedio.getText()));
        produto.setQtdeEstoque(parseDoubleSeguro(txtQtdeEstoque.getText()));
        produto.setValorUltimaCompra(parseDoubleSeguro(txtValorUltimaCompra.getText()));
        produto.setValorUltimaVenda(parseDoubleSeguro(txtValorUltimaVenda.getText()));

        boolean sucesso = controller.salvar(produto);
        if (sucesso) {
            carregarTabelaProdutos();
            JOptionPane.showMessageDialog(this, "Produto salvo com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar produto.");
        }
    }

    private void acaoAlterar() {
        Categoria categoria = (Categoria) comboCategoria.getSelectedItem();
        if (categoria == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma categoria.");
            return;
        }

        Produto produto = new Produto();
        produto.setId(Integer.parseInt(txtId.getText()));
        produto.setNome(txtNome.getText());
        produto.setCategoria(categoria);
        produto.setPrecoMedio(parseDoubleSeguro(txtPrecoMedio.getText()));
        produto.setQtdeEstoque(parseDoubleSeguro(txtQtdeEstoque.getText()));
        produto.setValorUltimaCompra(parseDoubleSeguro(txtValorUltimaCompra.getText()));
        produto.setValorUltimaVenda(parseDoubleSeguro(txtValorUltimaVenda.getText()));

        boolean sucesso = controller.alterar(produto);
        if (sucesso) {
            carregarTabelaProdutos();
            JOptionPane.showMessageDialog(this, "Produto alterado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao alterar produto.");
        }
    }

    private void acaoExcluir() {
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este produto?",
                "Confirmar exclusao",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        Produto produto = controller.buscarPorId(Integer.parseInt(txtId.getText()));
        if (produto == null) {
            JOptionPane.showMessageDialog(this, "Produto nao encontrado.");
            return;
        }

        boolean sucesso = controller.excluir(produto);
        if (sucesso) {
            limparCampos();
            carregarTabelaProdutos();
            JOptionPane.showMessageDialog(this, "Produto excluido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao excluir produto.");
        }
    }

    private void acaoPesquisar() {
        String idTexto = txtId.getText().trim();

        if (!idTexto.isEmpty()) {
            Produto produto = controller.buscarPorId(Integer.parseInt(idTexto));
            if (produto != null) {
                preencherCampos(produto);
                JOptionPane.showMessageDialog(this, "Produto encontrado!");
            } else {
                JOptionPane.showMessageDialog(this, "Produto nao encontrado.");
            }
            return;
        }

        carregarTabelaProdutos();
    }

    private void preencherCampos(Produto produto) {
        txtId.setText(String.valueOf(produto.getId()));
        txtNome.setText(produto.getNome());
        txtPrecoMedio.setText(String.valueOf(produto.getPrecoMedio()));
        txtQtdeEstoque.setText(String.valueOf(produto.getQtdeEstoque()));
        txtValorUltimaCompra.setText(String.valueOf(produto.getValorUltimaCompra()));
        txtValorUltimaVenda.setText(String.valueOf(produto.getValorUltimaVenda()));
        if (produto.getCategoria() != null) {
            comboCategoria.setSelectedItem(produto.getCategoria());
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtPrecoMedio.setText("");
        txtQtdeEstoque.setText("");
        txtValorUltimaCompra.setText("");
        txtValorUltimaVenda.setText("");
    }

    private double parseDoubleSeguro(String texto) {
        try {
            return Double.parseDouble(texto.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    private void carregarTabelaProdutos() {
        modeloTabela.setRowCount(0);
        for (Produto produto : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] {
                    produto.getId(), produto.getNome(),
                    produto.getCategoria() != null ? produto.getCategoria().getNome() : "",
                    produto.getPrecoMedio(), produto.getQtdeEstoque(),
                    produto.getValorUltimaCompra(), produto.getValorUltimaVenda()
            });
        }
    }

}