package br.com.brecho.api.model.midia;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroMidia(
    @NotNull
    Integer produtoId,

    @NotBlank
    String url,

    @NotNull
    TipoMidia tipo
) {}