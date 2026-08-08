package br.dev.ocram;

import br.dev.ocram.services.ProdutoService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {

        ProdutoService produtoService = new ProdutoService();

        produtoService.cadastrarProduto();
    }
}
