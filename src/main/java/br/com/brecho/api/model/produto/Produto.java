
package br.com.brecho.api.model.produto;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.com.brecho.api.model.cliente.Cliente;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Produtos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "produtoId")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "produto_id")
    private Integer produtoId;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "produto_descricao", nullable = false, length = 255)
    private String descricao;

    @Column(name = "produto_preco", nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(name = "produto_data_de_cadastro", nullable = false)
    private LocalDate dataDeCadastro;

    @Enumerated(EnumType.STRING)
    @Column(name = "produto_genero", nullable = false)
    private Genero genero;

    @Column(name = "produto_faixaEtaria", nullable = false)
    private Integer faixaEtaria;

    // 1 = DISPONIVEL
    // 2 = RESERVADO
    // 3 = VENDIDO
    // 4 = EXPIRADO
    // 5 = DEVOLVIDO
    @Column(name = "produto_status", nullable = false)
    private Integer status;

    @Column(name = "produto_imagem")
    private String imagem;

    public Produto(DadosCadastroProduto dados, Cliente cliente) {
        this.cliente = cliente;
        this.descricao = dados.descricao();
        this.preco = dados.preco();
        this.dataDeCadastro = LocalDate.now();
        this.genero = dados.genero();
        this.faixaEtaria = dados.faixaEtaria();
        this.status = 1;
        this.imagem = dados.imagem();
    }

    public void atualizarInformacoes(DadosAtualizacaoProduto dados) {
        if (dados.descricao() != null) {
            this.descricao = dados.descricao();
        }

        if (dados.preco() != null) {
            this.preco = dados.preco();
        }

        if (dados.genero() != null) {
            this.genero = dados.genero();
        }

        if (dados.faixaEtaria() != null) {
            this.faixaEtaria = dados.faixaEtaria();
        }

        if (dados.imagem() != null) {
            this.imagem = dados.imagem();
        }
    }
}
