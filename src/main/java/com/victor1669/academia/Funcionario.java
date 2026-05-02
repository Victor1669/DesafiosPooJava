package com.victor1669.academia;

public abstract class Funcionario implements IPagamento {

    protected String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public abstract void calcularBonus();

    public void mostrarDados() {
        System.out.println("Nome: " + nome + "; Salario: " + salario + ".");
    }

}
