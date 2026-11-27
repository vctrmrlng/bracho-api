package br.com.brecho.api.model.midia;

public record DadosCadastroMidia(
    Integer produtoId,
    String url,
    TipoMidia tipo
) {}