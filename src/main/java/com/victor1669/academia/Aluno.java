package com.victor1669.academia;

public class Aluno {

    private String nome;
    private int idade;
    private double dinheiro;

    private int planosAtivos;

    public Aluno(String nome, int idade, double dinheiro) {
        this.nome = nome;
        this.idade = idade;
        this.dinheiro = dinheiro;
    }

    public void apresentar() {
        System.out.println("Aluno " + nome + ", " + idade + " anos esta presente.");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getPlanosAtivos() {
        return planosAtivos;
    }

    public void setPlanosAtivos(int planosAtivos) {
        this.planosAtivos = planosAtivos;
    }

    public double getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(double dinheiro) {
        this.dinheiro = dinheiro;
    }

}
