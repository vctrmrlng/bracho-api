package br.com.brecho.api.model.cliente;

public record DadosAtualizacaoCliente(
    Integer clienteId,
    String nome,
    String telefone,
    String email,
    String chavePix
) {
}