package br.dev.ocram;

import br.dev.ocram.controllers.PedidoController;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {

    var pedidoCOntroller = new PedidoController();

        pedidoCOntroller.gerarPedido();
    }
}
