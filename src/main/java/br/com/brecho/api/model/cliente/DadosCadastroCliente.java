package br.com.brecho.api.model.cliente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DadosCadastroCliente(

    @NotBlank
    @Size(max = 200)
    String nome,

    @NotBlank
    @Size(min = 11, max = 11)
    String cpf,

    @NotBlank
    @Size(max = 20)
    String telefone,

    @NotBlank
    @Email
    @Size(max = 150)
    String email,

    @Size(max = 40)
    String chavePix,

    @NotBlank
    @Size(min = 6, max = 255)
    String senha

) {}