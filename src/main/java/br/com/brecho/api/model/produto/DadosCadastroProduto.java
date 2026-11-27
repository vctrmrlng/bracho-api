
package br.com.brecho.api.model.produto;

import java.math.BigDecimal;

public record DadosCadastroProduto(
    Integer clienteId,
    String descricao,
    BigDecimal preco,
    Genero genero,
    Integer faixaEtaria,
    String imagem
) {
}
