package br.dev.ocram.entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Cliente {

    private UUID id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private LocalDateTime dataCadastro;

    public UUID getId() {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getDataCadastro() {
        return this.dataCadastro;
    }

    public void setDataCadastro(LocalDateTime dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    @Override
    public String toString (){

        return  this.getId() + ";" +
                this.getNome() + ";" +
                this.getCpf() + ";" +
                this.getTelefone() + ";" +
                this.getEmail() + ";" +
                this.getDataCadastro();
    }
}
