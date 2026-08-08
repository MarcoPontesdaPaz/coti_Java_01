package br.dev.ocram.entities;

import br.dev.ocram.enums.Categoria;

import java.time.LocalDateTime;
import java.util.UUID;

public class Produto {

    private UUID id;
    private String nome;
    private Double preco;
    private Integer quantidade;
    private Categoria categoria;
    private LocalDateTime localDateTime;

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

    public Integer getQuantidade() {

        return quantidade;
    }
    public void setQuantidade(Integer quantidade) {

        this.quantidade = quantidade;
    }

    public Categoria getCategoria() {
        return categoria;
    }
    public void setCategoria(Categoria categoria) {

        this.categoria = categoria;
    }

    public LocalDateTime getLocalDateTime() {

        return localDateTime;
    }
    public void setLocalDateTime(LocalDateTime localDateTime) {

        this.localDateTime = localDateTime;
    }
}