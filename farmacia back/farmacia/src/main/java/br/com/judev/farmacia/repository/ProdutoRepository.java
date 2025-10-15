package br.com.judev.farmacia.repository;

import br.com.judev.farmacia.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {
    Optional<Produto> findById(Integer cdProduto);
    Optional<Produto> findAllByCdProduto(Integer cdProduto);
}
