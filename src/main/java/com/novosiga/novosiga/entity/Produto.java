package com.novosiga.novosiga.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer idProduto;

    @Column(nullable = false, length = 100)
    private String descricaoProduto;

    @Column(nullable = false, length = 50)
    private String marcaProduto;

    @Column(nullable = false, length = 50)
    private String modeloProduto;

    @Column(nullable = false)
    private Double valorProduto;

    @Lob
    private byte[] imagemProduto;

    @Column(length = 20)
    private String tipoImagem;

    //um produto pode aparecer em vários itens de pedidos
    //isso representa o lado 1
    @OneToMany(mappedBy = "produto")
    private List<ItemDoPedido> itens;
}
