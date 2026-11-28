package com.novosiga.novosiga.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.entity.Produto;
import com.novosiga.novosiga.repository.ProdutoRepository;

@Service
public class ProdutoService {

    // injeção de dependência do repositório de produtos
    @Autowired
    private ProdutoRepository produtoRepository;

    // método para salvar um produto
    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    // método para listar todos os produtos
    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    // método para excluir um produto pelo ID
    public void deleteById(Integer id) {
        produtoRepository.deleteById(id);
    }

    // método para buscar produto pelo ID
    public Produto findById(Integer id) {
        return produtoRepository.findById(id).orElse(null);
    }
}
