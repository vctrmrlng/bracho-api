
package br.com.brecho.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import br.com.brecho.api.model.produto.*;
import br.com.brecho.api.model.cliente.ClienteRepository;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping("/cadastro")
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroProduto dados) {
        var cliente = clienteRepository.findById(dados.clienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        produtoRepository.save(new Produto(dados, cliente));
    }

    @GetMapping("/{id}")
    public DadosListagemProduto buscarPorId(@PathVariable Integer id) {
        var produto = produtoRepository.getReferenceById(id);
        return new DadosListagemProduto(produto);
    }

    @PutMapping
    @Transactional
    public void atualizar(@RequestBody @Valid DadosAtualizacaoProduto dados) {
        var produto = produtoRepository.findById(dados.produtoId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        produto.atualizarInformacoes(dados);
        
    }

    @GetMapping
    public List<DadosListagemProduto> listar() {
        return produtoRepository.findAll()
                .stream()
                .map(DadosListagemProduto::new)
                .toList();
    }
}
