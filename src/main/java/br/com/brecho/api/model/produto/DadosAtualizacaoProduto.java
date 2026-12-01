package br.com.brecho.api.model.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DadosAtualizacaoProduto(
    Integer produtoId,

    @Size(max = 255)
    String descricao,

    @Positive
    BigDecimal preco,

    Genero genero,

    Integer faixaEtaria,

    String imagem
) {
}