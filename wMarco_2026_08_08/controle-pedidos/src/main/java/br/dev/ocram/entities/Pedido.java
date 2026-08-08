package br.dev.ocram.entities;

import br.dev.ocram.enums.StatusPedido;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Pedido {

    private UUID id;
    private Cliente cliente;
    private LocalDateTime dataHora;
    private Double valor;
    private StatusPedido status;
    private List<ItemPedido> itensPedido;            //   import do java.util

    public Pedido () {
        this.id = UUID.randomUUID();
        this.cliente = new Cliente();
        this.dataHora = LocalDateTime.now();
        this.valor = 0.0;
        status = StatusPedido.PENDENTE;
        itensPedido  = new ArrayList<ItemPedido>();
    }

    public Pedido ( Cliente cliente
                ,   Double valor
                ,   List<ItemPedido> itensPedido) {
        this.id = UUID.randomUUID();
        this.cliente = cliente;
        this.dataHora = LocalDateTime.now();
        this.valor = valor;
        status = StatusPedido.PENDENTE;
        this.itensPedido  = itensPedido;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public List<ItemPedido> getItensPedido() {
        return itensPedido;
    }

    public void setItensPedido(List<ItemPedido> itensPedido) {
        this.itensPedido = itensPedido;
    }
}




