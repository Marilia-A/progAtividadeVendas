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

import vendas.controller.FormaPagamentoController;
import vendas.model.FormaPagamento;

public class TelaFormaPagamento extends JFrame {

    private final JTextField txtId;
    private final JTextField txtNome;
    private final JTextField txtQtdeParcela;
    private final JTextField txtPrazo;
    private final JTextField txtAvistaAprazo;

    private final JButton btnSalvar;
    private final JButton btnAlterar;
    private final JButton btnExcluir;
    private final JButton btnPesquisar;
    private final JTable tabelaFormas;
    private final DefaultTableModel modeloTabela;
    private final FormaPagamentoController controller;

    public TelaFormaPagamento() {
        setTitle("Tela Forma de Pagamento");
        setSize(600, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new FormaPagamentoController();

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
        painelCampos.add(new JLabel("Qtde Parcela:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtQtdeParcela = new JTextField();
        txtQtdeParcela.setColumns(22);
        painelCampos.add(txtQtdeParcela, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Prazo (dias):"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtPrazo = new JTextField();
        txtPrazo.setColumns(22);
        painelCampos.add(txtPrazo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Avista(0)/Aprazo(1):"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtAvistaAprazo = new JTextField();
        txtAvistaAprazo.setColumns(22);
        painelCampos.add(txtAvistaAprazo, gbc);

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
                "Id", "Nome", "Qtde Parcela", "Prazo", "Avista/Aprazo"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaFormas = new JTable(modeloTabela);
        tabelaFormas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int linha = tabelaFormas.getSelectedRow();
                    if (linha >= 0) {
                        txtId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
                        txtNome.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
                        txtQtdeParcela.setText(String.valueOf(modeloTabela.getValueAt(linha, 2)));
                        txtPrazo.setText(String.valueOf(modeloTabela.getValueAt(linha, 3)));
                        txtAvistaAprazo.setText(String.valueOf(modeloTabela.getValueAt(linha, 4)));
                    }
                }
            }
        });

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelCampos, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaFormas), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnPesquisar.addActionListener(e -> acaoPesquisar());

        carregarTabelaFormas();
    }

    private void acaoSalvar() {
        FormaPagamento forma = new FormaPagamento();
        forma.setNome(txtNome.getText());
        forma.setQtdeParcela(parseIntSeguro(txtQtdeParcela.getText()));
        forma.setPrazo(parseIntSeguro(txtPrazo.getText()));
        forma.setAvistaAprazo(parseIntSeguro(txtAvistaAprazo.getText()));

        boolean sucesso = controller.salvar(forma);
        if (sucesso) {
            carregarTabelaFormas();
            JOptionPane.showMessageDialog(this, "Forma de pagamento salva com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar forma de pagamento.");
        }
    }

    private void acaoAlterar() {
        FormaPagamento forma = new FormaPagamento();
        forma.setId(Integer.parseInt(txtId.getText()));
        forma.setNome(txtNome.getText());
        forma.setQtdeParcela(parseIntSeguro(txtQtdeParcela.getText()));
        forma.setPrazo(parseIntSeguro(txtPrazo.getText()));
        forma.setAvistaAprazo(parseIntSeguro(txtAvistaAprazo.getText()));

        boolean sucesso = controller.alterar(forma);
        if (sucesso) {
            carregarTabelaFormas();
            JOptionPane.showMessageDialog(this, "Forma de pagamento alterada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao alterar forma de pagamento.");
        }
    }

    private void acaoExcluir() {
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir esta forma de pagamento?",
                "Confirmar exclusao",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        FormaPagamento forma = controller.buscarPorId(Integer.parseInt(txtId.getText()));
        if (forma == null) {
            JOptionPane.showMessageDialog(this, "Forma de pagamento nao encontrada.");
            return;
        }

        boolean sucesso = controller.excluir(forma);
        if (sucesso) {
            limparCampos();
            carregarTabelaFormas();
            JOptionPane.showMessageDialog(this, "Forma de pagamento excluida com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao excluir forma de pagamento.");
        }
    }

    private void acaoPesquisar() {
        String idTexto = txtId.getText().trim();

        if (!idTexto.isEmpty()) {
            FormaPagamento forma = controller.buscarPorId(Integer.parseInt(idTexto));
            if (forma != null) {
                txtNome.setText(forma.getNome());
                txtQtdeParcela.setText(String.valueOf(forma.getQtdeParcela()));
                txtPrazo.setText(String.valueOf(forma.getPrazo()));
                txtAvistaAprazo.setText(String.valueOf(forma.getAvistaAprazo()));
                JOptionPane.showMessageDialog(this, "Forma de pagamento encontrada!");
            } else {
                JOptionPane.showMessageDialog(this, "Forma de pagamento nao encontrada.");
            }
            return;
        }

        carregarTabelaFormas();
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtQtdeParcela.setText("");
        txtPrazo.setText("");
        txtAvistaAprazo.setText("");
    }

    private int parseIntSeguro(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    private void carregarTabelaFormas() {
        modeloTabela.setRowCount(0);
        for (FormaPagamento forma : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] {
                    forma.getId(), forma.getNome(), forma.getQtdeParcela(),
                    forma.getPrazo(), forma.getAvistaAprazo()
            });
        }
    }

}