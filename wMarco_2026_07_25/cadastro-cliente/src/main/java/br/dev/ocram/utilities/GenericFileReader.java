package br.dev.ocram.utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class GenericFileReader {

    public void fileReader (File file){

        if (file.getParentFile() == null)  {

            System.out.println("Arquivo == null, inválido.");

        } else if (!file.exists()) {

            System.out.println("Arquivo [" + file.getName() + "] não encontrado.");

        } else if (! file.canRead()) {

            System.out.println("Arquivo [" + file.getName() + "] não pode ser lido.");

        } else {

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

                String linha;

                // O loop abaixo lê o arquivo linha por linha.
                // Quando o arquivo chega ao fim, o método readLine() retorna 'null' e o loop acaba.
                while ((linha = reader.readLine()) != null) {

                    System.out.println(linha); // Imprime a linha lida no console

                }

            } catch (IOException e) {
                System.out.println("Erro ao ler o arquivo: " + e.getMessage());
            }
        }
    }
}
