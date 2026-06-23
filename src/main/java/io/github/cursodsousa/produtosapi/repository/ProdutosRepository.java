package io.github.cursodsousa.produtosapi.repository;

import io.github.cursodsousa.produtosapi.mode.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutosRepository extends JpaRepository<Produto, String> {

    List<Produto> findByNome(String nome);
}
