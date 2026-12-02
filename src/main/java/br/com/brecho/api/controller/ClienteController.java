
package br.com.brecho.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import br.com.brecho.api.model.cliente.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/cadastro")
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroCliente dados) {
        Cliente cliente = new Cliente(dados);

        cliente.setSenha(passwordEncoder.encode(dados.senha()));

        clienteRepository.save(cliente);
    }

    @PostMapping("/login")
    public DadosListagemCliente login(@RequestBody @Valid DadosLoginCliente dados) {

        var cliente = clienteRepository.findByEmailIgnoreCase(dados.email())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "E-mail ou senha incorretos."
                ));

        if (!passwordEncoder.matches(dados.senha(), cliente.getSenha())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "E-mail ou senha incorretos."
            );
        }

        return new DadosListagemCliente(cliente);
    }

    @GetMapping("/{id}")
    public DadosListagemCliente buscarPorId(@PathVariable Integer id) {
        var cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return new DadosListagemCliente(cliente);
    }

    @PutMapping
    @Transactional
    public void atualizar(@RequestBody DadosAtualizacaoCliente dados) {
        var cliente = clienteRepository.findById(dados.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (dados.nome() != null) {
            cliente.setNome(dados.nome());
        }

        if (dados.telefone() != null) {
            cliente.setTelefone(dados.telefone());
        }

        if (dados.email() != null) {
            cliente.setEmail(dados.email());
        }

        if (dados.chavePix() != null) {
            cliente.setChavePix(dados.chavePix());
        }
    }
}
