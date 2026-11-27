package br.com.brecho.api.model.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosListagemReserva(
    Integer reservaId,
    Integer produtoId,
    Integer clienteId,
    LocalDate data,
    BigDecimal preco
) {
    public DadosListagemReserva(Reserva reserva) {
        this(
            reserva.getReservaId(),
            reserva.getProduto().getProdutoId(),
            reserva.getCliente().getClienteId(),
            reserva.getData(),
            reserva.getPreco()
        );
    }
}