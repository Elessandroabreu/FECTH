package br.com.judev.farmacia.controller;

import br.com.judev.farmacia.dto.ProdutoDto;
import br.com.judev.farmacia.model.Produto;
import br.com.judev.farmacia.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public ResponseEntity<Produto> salvar(@Valid @RequestBody ProdutoDto produtoDto){
        var produto = new Produto();
        BeanUtils.copyProperties(produtoDto, produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
    }

    @GetMapping
    public ResponseEntity<List<Produto>> getAll(){
        return ResponseEntity.ok(produtoRepository.findAll());
    }

    @GetMapping("/{cdProduto}")
    public ResponseEntity<Produto> getById(@PathVariable Integer cdProduto){
        Optional<Produto> produto = produtoRepository.findById(cdProduto);
        return ResponseEntity.status(HttpStatus.OK).body(produto.get());
    }
}
