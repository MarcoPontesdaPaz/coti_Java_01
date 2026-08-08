package br.dev.ocram;

import br.dev.ocram.entities.Cliente;
import br.dev.ocram.utilities.GenericFileReader;
import br.dev.ocram.utilities.GenericFileWriter;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    public static void main(String[] args) {

        File file = new File("D:\\wMarco\\cadastro-cliente\\clientes.csv");

        Scanner scanner = new Scanner (System.in);

        Boolean fim = false;

        System.out.println("Cadastro de Clientes");
        System.out.print("\n\n");

        while (!fim) {

            Cliente cliente = new Cliente();

            System.out.println("Informe dados do cliente");
            System.out.println("========================");

            System.out.print("Nome: ");
            cliente.setNome(scanner.nextLine());

            if (cliente.getNome().isBlank()){
                fim = true;
            } else {

                System.out.print("CPF: ");
                cliente.setCpf(scanner.nextLine());

                System.out.print("Telefone: ");
                cliente.setTelefone(scanner.nextLine());

                System.out.print("E-mail: ");
                cliente.setEmail(scanner.nextLine());

                cliente.setId(UUID.randomUUID());
                cliente.setDataCadastro(LocalDateTime.now());

                GenericFileWriter gfw = new GenericFileWriter();
                gfw.writeFile(file, cliente);

            }
        }
        scanner.close();

        // leitura do arquivo
        GenericFileReader gfr = new GenericFileReader();
        gfr.fileReader(file);
    }
}