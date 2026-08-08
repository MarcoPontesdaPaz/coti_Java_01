package br.dev.ocram.controllers;

import br.dev.ocram.entities.Produto;
import br.dev.ocram.services.ProdutoService;

import java.sql.SQLException;

public class ProdutoController {

    ProdutoService produtoService;

    public ProdutoController () {
        produtoService = new ProdutoService();
    }

    public int cadastrarProduto (Produto produto) throws SQLException {

        try{

            return produtoService.cadastrarProduto(produto);

        } catch (SQLException e) {
          throw e;
        }
    }
}


