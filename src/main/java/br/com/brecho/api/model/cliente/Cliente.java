
package br.com.brecho.api.model.cliente;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Clientes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "clienteId")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cliente_id")
    private Integer clienteId;

    @Column(name = "cliente_nome", nullable = false, length = 200)
    private String nome;

    @Column(name = "cliente_cpf", nullable = false, length = 11, unique = true)
    private String cpf;

    @Column(name = "cliente_telefone", nullable = false, length = 20)
    private String telefone;

    @Column(name = "cliente_email", nullable = false, length = 150, unique = true)
    private String email;

    @Column(name = "cliente_chavePix", length = 40)
    private String chavePix;

    @Column(name = "cliente_senha", nullable = false, length = 255)
    private String senha;

    public Cliente(DadosCadastroCliente dados) {
        this.nome = dados.nome();
        this.cpf = dados.cpf();
        this.telefone = dados.telefone();
        this.email = dados.email();
        this.chavePix = dados.chavePix();
        this.senha = dados.senha();
    }
}
