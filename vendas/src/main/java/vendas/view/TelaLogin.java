package vendas.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

import vendas.controller.UsuarioController;
import vendas.model.Usuario;

public class TelaLogin extends JFrame {

    private final JTextField txtLogin;
    private final JPasswordField txtSenha;
    private final JButton btnEntrar;
    private final JButton btnCadastrar;
    private final UsuarioController controller;

    public TelaLogin() {
        setTitle("Login - SisCom");
        setSize(380, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new UsuarioController();

        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCampos.add(new JLabel("Login:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtLogin = new JTextField();
        txtLogin.setColumns(18);
        painelCampos.add(txtLogin, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Senha:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtSenha = new JPasswordField();
        txtSenha.setColumns(18);
        painelCampos.add(txtSenha, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnEntrar = new JButton("Entrar");
        btnCadastrar = new JButton("Cadastrar Usuario");
        painelBotoes.add(btnEntrar);
        painelBotoes.add(btnCadastrar);

        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnEntrar.addActionListener(e -> acaoEntrar());
        btnCadastrar.addActionListener(e -> acaoCadastrar());
        txtSenha.addActionListener(e -> acaoEntrar());
    }

    private void acaoEntrar() {
        String login = txtLogin.getText().trim();
        String senha = new String(txtSenha.getPassword());

        if (login.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe login e senha.");
            return;
        }

        Usuario usuario = controller.autenticar(login, senha);
        if (usuario != null) {
            dispose();
            SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
        } else {
            JOptionPane.showMessageDialog(this, "Login ou senha invalidos.", "Erro", JOptionPane.ERROR_MESSAGE);
            txtSenha.setText("");
        }
    }

    private void acaoCadastrar() {
        new TelaUsuario().setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLogin().setVisible(true));
    }

}