package br.dev.ocram.interfaces;

import br.dev.ocram.entities.Pedido;

public interface PedidoService {

    public void exportar(Pedido pedido) throws Exception;
}
