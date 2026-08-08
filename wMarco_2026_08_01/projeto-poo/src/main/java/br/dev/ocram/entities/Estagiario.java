package br.dev.ocram.entities;

public class Estagiario extends Pessoa{

    private String curso;
    private Double bolsaAuxilio;

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public Double getBolsaAuxilio() {
        return bolsaAuxilio;
    }

    public void setBolsaAuxilio(Double bolsaAuxilio) {
        this.bolsaAuxilio = bolsaAuxilio;
    }
}
