package br.com.brecho.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.brecho.api.model.midia.*;
import br.com.brecho.api.model.produto.ProdutoRepository;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/midias")
public class MidiaController {

    @Autowired
    private MidiaRepository midiaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping("/cadastro")
    @Transactional
    public void cadastrar(@RequestBody DadosCadastroMidia dados) {
        var produto = produtoRepository.getReferenceById(dados.produtoId());

        var midia = new Midia();
        midia.setProduto(produto);
        midia.setUrl(dados.url());
        midia.setTipo(dados.tipo());

        midiaRepository.save(midia);
    }

    @GetMapping("/produto/{produtoId}")
    public List<Midia> listarPorProduto(@PathVariable Integer produtoId) {
        return midiaRepository.findByProdutoProdutoId(produtoId);
    }
}