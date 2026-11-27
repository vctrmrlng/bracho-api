package br.com.brecho.api.model.cliente;

public record DadosListagemCliente(
    Integer clienteId,
    String nome,
    String cpf,
    String telefone,
    String email,
    String chavePix
) {
    public DadosListagemCliente(Cliente cliente) {
        this(
            cliente.getClienteId(),
            cliente.getNome(),
            cliente.getCpf(),
            cliente.getTelefone(),
            cliente.getEmail(),
            cliente.getChavePix()
        );
    }
}