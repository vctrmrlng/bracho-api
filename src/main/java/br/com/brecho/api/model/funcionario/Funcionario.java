package br.com.brecho.api.model.funcionario;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Funcionarios")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "login")
public class Funcionario {

    @Id
    @Column(name = "funcionario_login", length = 20)
    private String login;

    @Column(name = "funcionario_senha", nullable = false, length = 255)
    private String senha;
}
