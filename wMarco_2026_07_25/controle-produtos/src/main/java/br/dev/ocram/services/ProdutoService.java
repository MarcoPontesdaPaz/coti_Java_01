package br.dev.ocram.services;

import br.dev.ocram.entities.Produto;
import br.dev.ocram.enums.Categoria;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Scanner;
import java.util.UUID;

public class ProdutoService {

    public void cadastrarProduto (){

        Produto produto = new Produto ();
        Scanner scanner = new Scanner(System.in);

        produto.setId (UUID.randomUUID());
        produto.setLocalDateTime(LocalDateTime.now());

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

        //  exibe dados
        System.out.println("\n\n\n");
        System.out.println("============================ \n");
        System.out.println("Id == " + produto.getId());
        System.out.println("Nome = " + produto.getNome());
        System.out.println("Preço = " + produto.getPreco().toString());
        System.out.println("Quantidade = " + produto.getQuantidade().toString());
        System.out.println("Categoria = " + produto.getCategoria());
        System.out.println("Datetime = " + produto.getLocalDateTime().toString());
    }
}