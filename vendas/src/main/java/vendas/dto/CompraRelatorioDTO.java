package vendas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CompraRelatorioDTO {
    private int compraId;
    private Date dataCompra;
    private String fornecedorNomeFantasia;
    private String fornecedorCnpj;
    private String produtoNome;
    private double quantidade;
    private double valorUnitario;
    private double subtotal;
    private double valorTotalCompra;
}