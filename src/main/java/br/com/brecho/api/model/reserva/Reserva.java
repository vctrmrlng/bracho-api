package br.com.brecho.api.model.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.com.brecho.api.model.cliente.Cliente;
import br.com.brecho.api.model.produto.Produto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Reservas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "reservaId")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reserva_id")
    private Integer reservaId;

    @ManyToOne
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "reserva_data", nullable = false)
    private LocalDate data;

    @Column(name = "reserva_preco", nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
}