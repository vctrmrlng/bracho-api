
package br.com.brecho.api.model.produto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosListagemProduto(
    Integer produtoId,
    Integer clienteId,
    String descricao,
    BigDecimal preco,
    LocalDate dataDeCadastro,
    Genero genero,
    Integer faixaEtaria,
    Integer status,
    String imagem
) {
    public DadosListagemProduto(Produto produto) {
        this(
            produto.getProdutoId(),
            produto.getCliente().getClienteId(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getDataDeCadastro(),
            produto.getGenero(),
            produto.getFaixaEtaria(),
            produto.getStatus(),
            produto.getImagem()
        );
    }
}
