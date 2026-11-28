package com.novosiga.novosiga.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novosiga.novosiga.entity.ItemDoPedido;
import com.novosiga.novosiga.entity.Pedido;
import com.novosiga.novosiga.entity.Produto;
import com.novosiga.novosiga.repository.PedidoRepository;
import com.novosiga.novosiga.repository.ProdutoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public void excluirPorId(Integer id) {
        if (!pedidoRepository.existsById(id)) {
            throw new IllegalArgumentException("Pedido não encontrado");
        }
        pedidoRepository.deleteById(id);
    }

    // Método para salvar um pedido
    public Pedido salvarPedido(Pedido pedido) {

        // Define a data automaticamente
        pedido.setDataPedido(LocalDate.now());

        // Para cada item do pedido
        for (ItemDoPedido item : pedido.getItens()) {

            // Busca o produto no banco de dados
            Produto produto = produtoRepository
                    .findById(item.getProduto().getIdProduto())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            // Define o produto completo no item
            item.setProduto(produto);

            // Define o preço atual do produto
            item.setPreco(produto.getValorProduto());

            // Calcula o subtotal
            item.atualizarSubtotal();

            // Liga o item ao pedido
            item.setPedido(pedido);
        }

        // Calcula o valor total do pedido
        pedido.atualizarTotal();

        // Salva o pedido e seus itens
        return pedidoRepository.save(pedido);
    }
}
