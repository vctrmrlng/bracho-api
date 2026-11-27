package br.com.brecho.api.model.midia;

import br.com.brecho.api.model.produto.Produto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Midias")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "midiaId")
public class Midia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "midia_id")
    private Integer midiaId;

    @ManyToOne
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(name = "midia_url", nullable = false, length = 255)
    private String url;

    @Enumerated(EnumType.STRING)
    @Column(name = "midia_tipo", nullable = false)
    private TipoMidia tipo;
}