
package br.com.brecho.api.controller;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import br.com.brecho.api.model.midia.*;
import br.com.brecho.api.model.produto.ProdutoRepository;

@RestController
@RequestMapping("/midias")
public class MidiaController {

    @Autowired
    private MidiaRepository midiaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping("/cadastro")
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroMidia dados) {
        var produto = produtoRepository.findById(dados.produtoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var midia = new Midia();
        midia.setProduto(produto);
        midia.setUrl(dados.url());
        midia.setTipo(dados.tipo());

        midiaRepository.save(midia);
    }
    
    @GetMapping("/produto/{produtoId}")
    public List<DadosListagemMidia> listarPorProduto(@PathVariable Integer produtoId) {
        produtoRepository.findById(produtoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return midiaRepository.findByProdutoProdutoId(produtoId)
                .stream()
                .map(DadosListagemMidia::new)
                .toList();
    }
}
