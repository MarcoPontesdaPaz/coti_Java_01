package br.dev.ocram.views;

import br.dev.ocram.controllers.ProdutoController;
import br.dev.ocram.entities.Produto;
import br.dev.ocram.enums.Categoria;
import br.dev.ocram.repositories.ProdutoRepository;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Scanner;
import java.util.UUID;

public class ProdutoView {

    Scanner scanner;
    ProdutoController produtoController;

    public ProdutoView () {

        scanner = new Scanner (System.in);
        produtoController = new ProdutoController();

    }

    public void cadastrarProduto() {

        Produto produto = new Produto ();

        //produto.setId (UUID.randomUUID());
        //produto.setLocalDateTime(LocalDateTime.now());

        System.out.println("Entre os dados de um produto \n");
        System.out.println("============================ \n");

        System.out.println("Nome:");
        produto.setNome(scanner.nextLine());

        System.out.println("Preço:");
        produto.setPreco(scanner.nextDouble());

        System.out.println("Quantidade:");
        produto.setQuantidade(scanner.nextInt());
        scanner.nextLine();

        System.out.println("Categoria:");
        for (Categoria categoria : Categoria.values()){
            System.out.println("\t" + categoria);
        }

        produto.setCategoria(Categoria.valueOf(scanner.nextLine().toUpperCase(Locale.ROOT)));
        System.out.println("============================ \n");

        try {

            produtoController.cadastrarProduto(produto);
            System.out.println("Produto cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar produto: " + e.getMessage());
        }
    }
}
