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

import vendas.controller.TipoContaController;
import vendas.model.TipoConta;

public class TelaTipoConta extends JFrame {

    private final JTextField txtId;
    private final JTextField txtDescricao;

    private final JButton btnSalvar;
    private final JButton btnAlterar;
    private final JButton btnExcluir;
    private final JButton btnPesquisar;
    private final JTable tabelaTipos;
    private final DefaultTableModel modeloTabela;
    private final TipoContaController controller;

    public TelaTipoConta() {
        setTitle("Tela Tipo de Conta");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new TipoContaController();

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
        painelCampos.add(new JLabel("Descricao:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtDescricao = new JTextField();
        txtDescricao.setColumns(22);
        painelCampos.add(txtDescricao, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvar = new JButton("Salvar");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnPesquisar);

        modeloTabela = new DefaultTableModel(new Object[] { "Id", "Descricao" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaTipos = new JTable(modeloTabela);
        tabelaTipos.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int linha = tabelaTipos.getSelectedRow();
                    if (linha >= 0) {
                        txtId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
                        txtDescricao.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
                    }
                }
            }
        });

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelCampos, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaTipos), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnPesquisar.addActionListener(e -> acaoPesquisar());

        carregarTabelaTipos();
    }

    private void acaoSalvar() {
        TipoConta tipoConta = new TipoConta();
        tipoConta.setDescricao(txtDescricao.getText());

        boolean sucesso = controller.salvar(tipoConta);
        if (sucesso) {
            carregarTabelaTipos();
            JOptionPane.showMessageDialog(this, "Tipo de conta salvo com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar tipo de conta.");
        }
    }

    private void acaoAlterar() {
        TipoConta tipoConta = new TipoConta();
        tipoConta.setId(Integer.parseInt(txtId.getText()));
        tipoConta.setDescricao(txtDescricao.getText());

        boolean sucesso = controller.alterar(tipoConta);
        if (sucesso) {
            carregarTabelaTipos();
            JOptionPane.showMessageDialog(this, "Tipo de conta alterado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao alterar tipo de conta.");
        }
    }

    private void acaoExcluir() {
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este tipo de conta?",
                "Confirmar exclusao",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        TipoConta tipoConta = controller.buscarPorId(Integer.parseInt(txtId.getText()));
        if (tipoConta == null) {
            JOptionPane.showMessageDialog(this, "Tipo de conta nao encontrado.");
            return;
        }

        boolean sucesso = controller.excluir(tipoConta);
        if (sucesso) {
            limparCampos();
            carregarTabelaTipos();
            JOptionPane.showMessageDialog(this, "Tipo de conta excluido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao excluir tipo de conta.");
        }
    }

    private void acaoPesquisar() {
        String idTexto = txtId.getText().trim();

        if (!idTexto.isEmpty()) {
            TipoConta tipoConta = controller.buscarPorId(Integer.parseInt(idTexto));
            if (tipoConta != null) {
                txtDescricao.setText(tipoConta.getDescricao());
                JOptionPane.showMessageDialog(this, "Tipo de conta encontrado!");
            } else {
                JOptionPane.showMessageDialog(this, "Tipo de conta nao encontrado.");
            }
            return;
        }

        carregarTabelaTipos();
    }

    private void limparCampos() {
        txtId.setText("");
        txtDescricao.setText("");
    }

    private void carregarTabelaTipos() {
        modeloTabela.setRowCount(0);
        for (TipoConta tipoConta : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] { tipoConta.getId(), tipoConta.getDescricao() });
        }
    }

}