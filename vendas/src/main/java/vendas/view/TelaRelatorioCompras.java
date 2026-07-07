package vendas.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;
import vendas.controller.CompraController;
import vendas.dto.CompraRelatorioDTO;

public class TelaRelatorioCompras extends JFrame {

    private final JTextField txtDataInicio;
    private final JTextField txtDataFim;
    private final JTextField txtFornecedorNome;
    private final JButton btnGerar;
    private final CompraController controller;

    public TelaRelatorioCompras() {
        setTitle("Relatorio de Compras");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new CompraController();

        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        painelCampos.add(new JLabel("Data Inicio (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtDataInicio = new JTextField();
        txtDataInicio.setColumns(15);
        painelCampos.add(txtDataInicio, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Data Fim (dd/MM/yyyy):"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtDataFim = new JTextField();
        txtDataFim.setColumns(15);
        painelCampos.add(txtDataFim, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        painelCampos.add(new JLabel("Fornecedor (nome):"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        txtFornecedorNome = new JTextField();
        txtFornecedorNome.setColumns(15);
        painelCampos.add(txtFornecedorNome, gbc);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnGerar = new JButton("Gerar Relatorio");
        painelBotoes.add(btnGerar);

        add(painelCampos, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnGerar.addActionListener(e -> acaoGerar());
    }

    private void acaoGerar() {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date dataInicio = txtDataInicio.getText().trim().isEmpty() ? null : sdf.parse(txtDataInicio.getText().trim());
            Date dataFim = txtDataFim.getText().trim().isEmpty() ? null : sdf.parse(txtDataFim.getText().trim());
            String fornecedorNome = txtFornecedorNome.getText().trim();

            List<CompraRelatorioDTO> dados = controller.gerarDadosRelatorio(dataInicio, dataFim, fornecedorNome);

            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("reports/RelatorioCompras.jrxml");
            if (inputStream == null) {
                throw new RuntimeException("Arquivo RelatorioCompras.jrxml nao encontrado no classpath.");
            }
            var jasperReport = JasperCompileManager.compileReport(inputStream);

            Map<String, Object> parametros = new HashMap<>();
            parametros.put("dataInicio", dataInicio);
            parametros.put("dataFim", dataFim);
            parametros.put("fornecedorNome", fornecedorNome);

            JasperPrint jasperPrint = JasperFillManager.fillReport(
                    jasperReport, parametros, new JRBeanCollectionDataSource(dados));

            JasperViewer.viewReport(jasperPrint, false);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao gerar relatorio: " + e.getMessage());
        }
    }

}