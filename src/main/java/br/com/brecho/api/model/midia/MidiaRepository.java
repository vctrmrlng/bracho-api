package br.com.brecho.api.model.midia;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MidiaRepository extends JpaRepository<Midia, Integer> {

    List<Midia> findByProdutoProdutoId(Integer produtoId);

}