
package br.com.brecho.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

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
    public void cadastrar(@RequestBody DadosCadastroProduto dados) {
        var cliente = clienteRepository.getReferenceById(dados.clienteId());
        produtoRepository.save(new Produto(dados, cliente));
    }

    @GetMapping("/{id}")
    public DadosListagemProduto buscarPorId(@PathVariable Integer id) {
        var produto = produtoRepository.getReferenceById(id);
        return new DadosListagemProduto(produto);
    }

    @PutMapping
    @Transactional
    public void atualizar(@RequestBody DadosAtualizacaoProduto dados) {
        var produto = produtoRepository.getReferenceById(dados.produtoId());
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
