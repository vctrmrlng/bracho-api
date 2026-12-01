package br.com.brecho.api.model.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DadosCadastroProduto(
    @NotNull
    Integer clienteId,

    @NotBlank
    @Size(max = 500)
    String descricao,

    @NotNull
    @Positive
    BigDecimal preco,

    @NotNull
    Genero genero,

    @NotNull
    Integer faixaEtaria,

    @NotBlank
    String imagem
) {
}