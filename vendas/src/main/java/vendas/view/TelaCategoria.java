package vendas.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import vendas.controller.CategoriaController;
import vendas.model.Categoria;

public class TelaCategoria extends JFrame {

    private final JTextField txtId;
    private final JTextField txtNome;

    private final JButton btnSalvar;
    private final JButton btnAlterar;
    private final JButton btnExcluir;
    private final JButton btnPesquisar;
    private final JTable tabelaCategorias;
    private final DefaultTableModel modeloTabela;
    private final CategoriaController controller;

    public TelaCategoria() {
        setTitle("Tela Categoria");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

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

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvar = new JButton("Salvar");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");
        controller = new CategoriaController();

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnPesquisar);

        modeloTabela = new DefaultTableModel(new Object[] { "Id", "Nome" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaCategorias = new JTable(modeloTabela);
        tabelaCategorias.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int linha = tabelaCategorias.getSelectedRow();
                    if (linha >= 0) {
                        txtId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
                        txtNome.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
                    }
                }
            }
        });

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelCampos, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaCategorias), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnPesquisar.addActionListener(e -> acaoPesquisar());

        carregarTabelaCategorias();
    }

    private void acaoSalvar() {
        Categoria categoria = new Categoria();
        categoria.setNome(txtNome.getText());
        boolean sucesso = controller.salvar(categoria);
        if (sucesso) {
            carregarTabelaCategorias();
            JOptionPane.showMessageDialog(this, "Categoria salva com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar categoria.");
        }
    }

    private void acaoAlterar() {
        Categoria categoria = new Categoria();
        categoria.setId(Integer.parseInt(txtId.getText()));
        categoria.setNome(txtNome.getText());

        boolean sucesso = controller.alterar(categoria);
        if (sucesso) {
            carregarTabelaCategorias();
            JOptionPane.showMessageDialog(this, "Categoria alterada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao alterar categoria.");
        }
    }

    private void acaoExcluir() {
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir esta categoria?",
                "Confirmar exclusao",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        Categoria categoria = controller.buscarPorId(Integer.parseInt(txtId.getText()));
        if (categoria == null) {
            JOptionPane.showMessageDialog(this, "Categoria nao encontrada.");
            return;
        }

        boolean sucesso = controller.excluir(categoria);
        if (sucesso) {
            txtId.setText("");
            txtNome.setText("");
            carregarTabelaCategorias();
            JOptionPane.showMessageDialog(this, "Categoria excluida com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao excluir categoria.");
        }
    }

    private void acaoPesquisar() {
        String idTexto = txtId.getText().trim();

        if (!idTexto.isEmpty()) {
            Categoria categoria = controller.buscarPorId(Integer.parseInt(idTexto));
            if (categoria != null) {
                txtNome.setText(categoria.getNome());
                JOptionPane.showMessageDialog(this, "Categoria encontrada!");
            } else {
                JOptionPane.showMessageDialog(this, "Categoria nao encontrada.");
            }
            return;
        }

        carregarTabelaCategorias();
    }

    private void carregarTabelaCategorias() {
        modeloTabela.setRowCount(0);
        for (Categoria categoria : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] { categoria.getId(), categoria.getNome() });
        }
    }

}