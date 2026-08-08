package br.dev.ocram;

import br.dev.ocram.entities.Estagiario;
import br.dev.ocram.entities.Funcionario;

import java.util.UUID;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {

        //doFuncionario ();

        doEstagiario();

    }

    public static void doEstagiario (){

        Estagiario estagiario = new Estagiario ();

        estagiario.setId(UUID.randomUUID());
        estagiario.setNome("Dhara Pontes");
        estagiario.setCpf("123.456.789-00");
        estagiario.setCurso("Análise de Sistemas");
        estagiario.setBolsaAuxilio(1000.0);

        System.out.println("\n\nDados do Estagiário_");
        System.out.println("ID: " + estagiario.getId());
        System.out.println("Nome: " + estagiario.getNome());
        System.out.println("CPF: " + estagiario.getCpf());
        System.out.println("Curso: " + estagiario.getCurso());
        System.out.println("Bolsa de Auxílio: " + estagiario.getBolsaAuxilio());

    }

    public static void doFuncionario (){

        Funcionario funcionario = new Funcionario();

        funcionario.setId(UUID.randomUUID());
        funcionario.setNome("Marco Pontes");
        funcionario.setCpf("123.456.789-00");
        funcionario.setMatricula("2026-0808");
        funcionario.setAdmissao(java.time.LocalDate.now());
        funcionario.setSalario(50000.0);
        funcionario.setCargo("Arquiteto de Soluções");

        System.out.println("\n\nDados do funcionário");
        System.out.println("ID: " + funcionario.getId());
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("CPF: " + funcionario.getCpf());
        System.out.println("Matrícula: " + funcionario.getMatricula());
        System.out.println("Admissão: " + funcionario.getAdmissao());
        System.out.println("Salário: " + funcionario.getSalario());
        System.out.println("Cargo: " + funcionario.getCargo());
    }
}