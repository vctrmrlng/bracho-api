package br.com.brecho.api.model.reserva;

import jakarta.validation.constraints.NotNull;

public record DadosCadastroReserva(
    @NotNull
    Integer produtoId,

    @NotNull
    Integer clienteId
) {}