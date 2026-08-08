package br.dev.ocram.repositories;

import br.dev.ocram.entities.Produto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProdutoRepository {

    public int inserir (Produto produto) throws SQLException {

        String host = "jdbc:postgresql://127.0.0.1:5433/ocramDB";
        String user = "ocramUser";
        String pass = "ocramUser.Password0";

        String query = """
                       INSERT INTO produtos (nome, preco, quantidade, categoria) 
                       VALUES               (?, ?, ?, ?)
                       """;

        try (Connection con = DriverManager.getConnection(host, user, pass);
             PreparedStatement  statement = con.prepareStatement(query)){

            statement.setObject(1, produto.getNome());
            statement.setObject(2, produto.getPreco());
            statement.setObject(3, produto.getQuantidade());
            statement.setString(4, produto.getCategoria().name());
            //statement.setObject(6, produto.getLocalDateTime());

            return statement.executeUpdate ();
        }
    }
}