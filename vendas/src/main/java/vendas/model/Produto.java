package vendas.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String nome;

    private double precoMedio;

    private double qtdeEstoque;

    private double valorUltimaCompra;

    private double valorUltimaVenda;

    @ManyToOne
    private Categoria categoria;

    @ToString.Exclude
    @OneToMany(mappedBy = "produto")
    private List<ProdutoFornecedor> fornecedores;

}