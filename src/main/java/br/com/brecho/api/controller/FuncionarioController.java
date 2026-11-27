
package br.com.brecho.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.brecho.api.model.funcionario.*;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @PostMapping("/login")
    @Transactional
    public void login(@RequestBody DadosCadastroFuncionario dados) {
        funcionarioRepository.findById(dados.login());
    }
}
