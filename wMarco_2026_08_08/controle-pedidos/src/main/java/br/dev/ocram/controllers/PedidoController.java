package br.dev.ocram.controllers;

import br.dev.ocram.entities.Cliente;
import br.dev.ocram.entities.ItemPedido;
import br.dev.ocram.entities.Pedido;
import br.dev.ocram.entities.Produto;
import br.dev.ocram.interfaces.PedidoService;
import br.dev.ocram.services.PedidoJsonService;
import br.dev.ocram.services.PedidoXMLService;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoController {

    public void gerarPedido()   {

        // Cria o cliente
        Cliente cliente = new Cliente ("Marco Pontes", "marcopontes@uol.com.br");

        // Itens do pedido
        ItemPedido item1 = new ItemPedido(new Produto ("Notebook DELL", 19500.0), 1);

        ItemPedido item2 = new ItemPedido(new Produto ("monitor Samsung", 1500.0), 1);

        ItemPedido item3 = new ItemPedido(new Produto ("Teclado e mouse DELL", 500.0), 1    );

        ItemPedido item4 = new ItemPedido(new Produto ("Cadeira Gamer DELL", 1500.0), 1);

        List<ItemPedido> itensDoPedido = new ArrayList<ItemPedido>();

        itensDoPedido.add(item1);
        itensDoPedido.add(item2);
        itensDoPedido.add(item3);
        itensDoPedido.add(item4);

        // Cria o pedido
        Pedido pedido = new Pedido( cliente
                                ,   23000.0
                                ,   itensDoPedido);

        var opcao = JOptionPane.showInputDialog("Escolha 1 (Json) ou 2 (XML)");

        PedidoService service;

        switch (Integer.parseInt(opcao)) {
            case 1:
                service = new PedidoJsonService();
                break;

            case 2:
                service = new PedidoXMLService();
                break;

            default:
                JOptionPane.showMessageDialog(null, "Opção inválida!");
                return;
        }

        try {
            service.exportar(pedido);

            JOptionPane.showMessageDialog(null, "Pedido exportado com sucesso!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Erro ao exportar pedido!");

        }
    }
}