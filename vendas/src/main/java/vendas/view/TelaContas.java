package vendas.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import vendas.controller.FinanceiroParcelaController;
import vendas.model.FinanceiroParcela;

public class TelaContas extends JFrame {

    private final JButton btnDarBaixa;
    private final JButton btnAtualizar;
    private final JTable tabelaParcelas;
    private final DefaultTableModel modeloTabela;
    private final FinanceiroParcelaController controller;

    public TelaContas() {
        setTitle("Tela Contas a Pagar/Receber");
        setSize(750, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        controller = new FinanceiroParcelaController();

        modeloTabela = new DefaultTableModel(new Object[] {
                "Id", "Parcela", "Vencimento", "Pagamento", "Vlr Original", "Vlr Final", "Status"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaParcelas = new JTable(modeloTabela);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnDarBaixa = new JButton("Dar Baixa");
        btnAtualizar = new JButton("Atualizar");
        painelBotoes.add(btnDarBaixa);
        painelBotoes.add(btnAtualizar);

        add(new JScrollPane(tabelaParcelas), BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnDarBaixa.addActionListener(e -> acaoDarBaixa());
        btnAtualizar.addActionListener(e -> carregarTabelaParcelas());

        carregarTabelaParcelas();
    }

    private void acaoDarBaixa() {
        int linha = tabelaParcelas.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma parcela.");
            return;
        }

        int id = (int) modeloTabela.getValueAt(linha, 0);
        FinanceiroParcela parcela = controller.buscarPorId(id);
        if (parcela == null) {
            JOptionPane.showMessageDialog(this, "Parcela nao encontrada.");
            return;
        }

        if (parcela.getStatus() == 1) {
            JOptionPane.showMessageDialog(this, "Esta parcela ja esta com baixa dada.");
            return;
        }

        int confirmacao = JOptionPane.showConfirmDialog(
                this,
                "Confirmar baixa desta parcela?",
                "Confirmar baixa",
                JOptionPane.YES_NO_OPTION);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        boolean sucesso = controller.darBaixa(parcela, 1);
        if (sucesso) {
            carregarTabelaParcelas();
            JOptionPane.showMessageDialog(this, "Baixa dada com sucesso!");
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao dar baixa.");
        }
    }

    private void carregarTabelaParcelas() {
        modeloTabela.setRowCount(0);
        for (FinanceiroParcela parcela : controller.listarTodos()) {
            modeloTabela.addRow(new Object[] {
                    parcela.getId(),
                    parcela.getNParcela(),
                    parcela.getDataVencimento(),
                    parcela.getDataPagamento(),
                    parcela.getValorOriginal(),
                    parcela.getValorFinal(),
                    parcela.getStatus() == 0 ? "Pendente" : "Pago"
            });
        }
    }

}