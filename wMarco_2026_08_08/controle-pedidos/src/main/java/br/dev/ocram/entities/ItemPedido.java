package br.dev.ocram.entities;

import java.util.UUID;

public class ItemPedido {

    private UUID id;
    private Produto produto;
    private Integer quantidade;

    public ItemPedido(){
        this.id = UUID.randomUUID();
        produto = new Produto();
        this.quantidade = 1;
    }

    public ItemPedido (     UUID id
                        ,   Produto produto
                        ,   Integer quantidade){
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public ItemPedido ( Produto produto
                    ,   Integer quantidade){
        this.id = UUID.randomUUID();
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}