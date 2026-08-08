package br.dev.ocram.entities;

import java.util.UUID;

public class Produto {

    private UUID id;
    private String nome;
    private Double preco;

    public Produto ()
    {
        this.id = UUID.randomUUID();
    }

    public Produto (    UUID id
                    ,   String nome
                    ,   Double preco){

        this.id = id;
        this.nome = nome;
        this.preco = preco;

    }

    public Produto (    String nome
                   ,   Double preco){

        this.id = UUID.randomUUID();
        this.nome = nome;
        this.preco = preco;

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
