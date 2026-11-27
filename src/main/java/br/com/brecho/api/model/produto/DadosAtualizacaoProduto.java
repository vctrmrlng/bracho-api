
package br.com.brecho.api.model.produto;

import java.math.BigDecimal;

public record DadosAtualizacaoProduto(
    Integer produtoId,
    String descricao,
    BigDecimal preco,
    Genero genero,
    Integer faixaEtaria,
    String imagem
) {
}
