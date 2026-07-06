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
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import vendas.controller.UsuarioController;
import vendas.model.Usuario;

public class TelaUsuario extends JFrame {

    private final JTextField txtId;
    private final JTextField txtNome;
    private final JTextField txtLogin;
    private final JPasswordField txtSenha;

    private final JButton btnSalvar;
    private final JButton btnAlterar;
    private final JButton btnExcluir;
    private final JButton btnPesquisar;
    private final JTable tabelaUsuarios;
    private final DefaultTableModel modeloTabela;
    private final UsuarioController controller;

    public TelaUsuario() {
        setTitle("Tela Usuario");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new UsuarioController();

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
        painelCampos.add(new JLabel("Login:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtLogin = new JTextField();
        txtLogin.setColumns(22);
        painelCampos.add(txtLogin, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtSenha = new JPasswordField();
        txtSenha.setColumns(22);
        painelCampos.add(txtSenha, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnSalvar = new JButton("Salvar");
        btnAlterar = new JButton("Alterar");
        btnExcluir = new JButton("Excluir");
        btnPesquisar = new JButton("Pesquisar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnAlterar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnPesquisar);

        modeloTabela = new DefaultTableModel(new Object[] { "Id", "Nome", "Login" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaUsuarios = new JTable(modeloTabela);
        tabelaUsuarios.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int linha = tabelaUsuarios.getSelectedRow();
                    if (linha >= 0) {
                        txtId.setText(String.valueOf(modeloTabela.getValueAt(linha, 0)));
                        txtNome.setText(String.valueOf(modeloTabela.getValueAt(linha, 1)));
                        txtLogin.setText(String.valueOf(modeloTabela.getValueAt(linha, 2)));
                        txtSenha.setText("");
                    }
                }
            }
        });

        JPanel painelCentral = new JPanel(new BorderLayout(8, 8));
        painelCentral.add(painelCampos, BorderLayout.NORTH);
        painelCentral.add(new JScrollPane(tabelaUsuarios), BorderLayout.CENTER);

        add(painelCentral, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> acaoSalvar());
        btnAlterar.addActionListener(e -> acaoAlterar());
        btnExcluir.addActionListener(e -> acaoExcluir());
        btnPesquisar.addActionListener(e -> acaoPesquisar());

        carregarTabelaUsuarios();
    }

    private void acaoSalvar() {
        Usuario usuario = new Usuario();
        usuario.setNome(txtNome.getText());
        usuario.setLogin(txtLogin.getText());
        usuario.setSenha(new String(txtSenha.getPassword()));

        boolean sucesso = controller.salvar(usuario);
        if (sucesso) {
            carregarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Usuario salvo com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar usuario.");
        }
    }

    private void acaoAlterar() {
        Usuario usuario = new Usuario();
        usuario.setId(Integer.parseInt(txtId.getText()));
        usuario.setNome(txtNome.getText());
        usuario.setLogin(txtLogin.getText());
        usuario.setSenha(new String(txtSenha.getPassword()));

        boolean sucesso = controller.alterar(usuario);
        if (sucesso) {
            carregarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Usuario alterado com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao alterar usuario.");
        }
    }

    private void acaoExcluir() {
        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente excluir este usuario?",
                "Confirmar exclusao",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        Usuario usuario = controller.buscarPorId(Integer.parseInt(txtId.getText()));
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Usuario nao encontrado.");
            return;
        }

        boolean sucesso = controller.excluir(usuario);
        if (sucesso) {
            limparCampos();
            carregarTabelaUsuarios();
            JOptionPane.showMessageDialog(this, "Usuario excluido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao excluir usuario.");
        }
    }

    private void acaoPesquisar() {
        String idTexto = txtId.getText().trim();

        if (!idTexto.isEmpty()) {
            Usuario usuario = controller.buscarPorId(Integer.parseInt(idTexto));
            if (usuario != null) {
                txtNome.setText(usuario.getNome());
                txtLogin.setText(usuario.getLogin());
                txtSenha.setText("");
                JOptionPane.showMessageDialog(this, "Usuario encontrado!");
            } else {
                JOptionPane.showMessageDialog(this, "Usuario nao encontrado.");
            }
            return;
        }

        carregarTabelaUsuarios();
    }

    private void limparCampos() {
        txtId.setText("");
        txtNome.setText("");
        txtLogin.setText("");
        txtSenha.setText("");
    }

    private void carregarTabelaUsuarios() {
        modeloTabela.setRowCount(0);
        for (Usuario usuario : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] { usuario.getId(), usuario.getNome(), usuario.getLogin() });
        }
    }

}