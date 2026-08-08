package br.dev.ocram.services;

import br.dev.ocram.entities.Produto;
import br.dev.ocram.enums.Categoria;
import br.dev.ocram.repositories.ProdutoRepository;

import java.sql.SQLClientInfoException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Scanner;
import java.util.UUID;

public class ProdutoService {

    ProdutoRepository produtoRepository;

    public ProdutoService (){

        produtoRepository = new ProdutoRepository();
    }

    public int cadastrarProduto (Produto produto) throws SQLException {

        try {
            return produtoRepository.inserir(produto);

        } catch (SQLException e ){
            throw e;
        }
    }
}