package br.com.brecho.api.controller;

import java.time.LocalDate;
import java.util.List;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import br.com.brecho.api.model.reserva.*;
import br.com.brecho.api.model.produto.ProdutoRepository;
import br.com.brecho.api.model.cliente.ClienteRepository;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @PostMapping
    @Transactional
    public void reservar(@RequestBody @Valid DadosCadastroReserva dados) {

        var produto = produtoRepository.findById(dados.produtoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (produto.getStatus() != 1) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Produto não está disponível para reserva");
        }

        var cliente = clienteRepository.findById(dados.clienteId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
            
        var reserva = new Reserva();
        reserva.setProduto(produto);
        reserva.setCliente(cliente);
        reserva.setData(LocalDate.now());
        reserva.setPreco(produto.getPreco());

        produto.setStatus(2);

        reservaRepository.save(reserva);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<DadosListagemReserva> listarPorCliente(@PathVariable Integer clienteId) {
        return reservaRepository.findByClienteClienteId(clienteId)
                .stream()
                .map(DadosListagemReserva::new)
                .toList();
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void cancelar(@PathVariable Integer id) {

        var reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var produto = reserva.getProduto();
        produto.setStatus(1);

        reservaRepository.delete(reserva);
    }
}