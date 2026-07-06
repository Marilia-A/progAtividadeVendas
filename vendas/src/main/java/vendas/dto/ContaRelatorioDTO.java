package vendas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ContaRelatorioDTO {
    private int parcelaId;
    private int nParcela;
    private Date dataVencimento;
    private Date dataPagamento;
    private double valorOriginal;
    private double valorFinal;
    private int status;
    private int pagarOuReceber;
    private String tipoContaDescricao;
}