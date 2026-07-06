package vendas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class VendaRelatorioDTO {
    private int vendaId;
    private Date dataVenda;
    private String clienteNome;
    private String clienteCpf;
    private String produtoNome;
    private double quantidade;
    private double precoUnitario;
    private double subtotal;
    private double valorTotalVenda;
}