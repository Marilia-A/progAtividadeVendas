package vendas.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

import vendas.dao.FinanceiroParcelaDAO;
import vendas.dto.ContaRelatorioDTO;
import vendas.model.FinanceiroParcela;

public class FinanceiroParcelaController {

    private static final Logger logger = Logger.getLogger(FinanceiroParcelaController.class);
    private final FinanceiroParcelaDAO dao = new FinanceiroParcelaDAO();

    public boolean salvar(FinanceiroParcela parcela) {
        if (parcela.getFinanceiro() == null) {
            return false;
        }
        if (parcela.getTipoConta() == null) {
            return false;
        }
        parcela.setValorFinal(parcela.getValorOriginal() - parcela.getDesconto() + parcela.getAcrescimo());
        return dao.salvar(parcela);
    }

    public boolean darBaixa(FinanceiroParcela parcela, int novoStatus) {
        parcela.setStatus(novoStatus);
        parcela.setDataPagamento(new Date());
        boolean atualizado = dao.alterar(parcela);
        if (atualizado) {
            logger.info("Baixa dada na parcela " + parcela.getId());
        }
        return atualizado;
    }

    public boolean alterar(FinanceiroParcela parcela) {
        return dao.alterar(parcela);
    }

    public boolean excluir(FinanceiroParcela parcela) {
        return dao.excluir(parcela);
    }

    public FinanceiroParcela buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<FinanceiroParcela> listarTodos() {
        return dao.listarTodos();
    }

    public List<ContaRelatorioDTO> gerarDadosRelatorio(Date dataInicio, Date dataFim) {
        List<FinanceiroParcela> parcelas = dao.buscarParaRelatorio(dataInicio, dataFim);
        List<ContaRelatorioDTO> dtos = new ArrayList<>();

        for (FinanceiroParcela parcela : parcelas) {
            ContaRelatorioDTO dto = new ContaRelatorioDTO();
            dto.setParcelaId(parcela.getId());
            dto.setNumeroParcela(parcela.getNParcela());
            dto.setDataVencimento(parcela.getDataVencimento());
            dto.setDataPagamento(parcela.getDataPagamento());
            dto.setValorOriginal(parcela.getValorOriginal());
            dto.setValorFinal(parcela.getValorFinal());
            dto.setStatus(parcela.getStatus());
            dto.setPagarOuReceber(parcela.getFinanceiro().getPagarOuReceber());
            dto.setTipoContaDescricao(parcela.getTipoConta().getDescricao());
            dtos.add(dto);
        }
        return dtos;
    }
}