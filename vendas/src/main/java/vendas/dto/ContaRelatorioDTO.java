package vendas.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ContaRelatorioDTO {
    private int parcelaId;
    private int numeroParcela;
    private Date dataVencimento;
    private Date dataPagamento;
    private double valorOriginal;
    private double valorFinal;
    private int status;
    private int pagarOuReceber;
    private String tipoContaDescricao;
}