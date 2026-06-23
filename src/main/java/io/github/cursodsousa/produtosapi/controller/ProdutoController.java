package io.github.cursodsousa.produtosapi.controller;

import io.github.cursodsousa.produtosapi.mode.Produto;
import io.github.cursodsousa.produtosapi.repository.ProdutosRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutosRepository produtoRepository;

    public ProdutoController(ProdutosRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        System.out.println("Produto Recebido " + produto);
        var id = UUID.randomUUID().toString();
        produto.setId(id);
        produtoRepository.save(produto);
        return produto;
    }

    @GetMapping("/{id}")
    public Produto obterPorId(@PathVariable("id") String id){
    //    Optional<Produto> produto = produtoRepository.findById(id);
    //    return produto.isPresent() ? produto.get() : null;
    return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("{id}")
    public void deletar(@PathVariable("id") String id){
        produtoRepository.deleteById(id);
    }

    @PutMapping("{id}")
    public void atualizar (@PathVariable("id") String id,
                           @RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    public List<Produto> buscar(@RequestParam("nome") String nome ){
        return produtoRepository.findByNome(nome);
    }


}

