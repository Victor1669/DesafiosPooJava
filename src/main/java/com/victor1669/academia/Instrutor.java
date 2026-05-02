package com.victor1669.academia;

public class Instrutor extends Funcionario {

    public Instrutor(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularBonus() {
        System.out.println("Nome: " + nome + "; Bonus: " + salario / 20);
    }

    @Override
    public void processarPagamento(double valor) {
        this.salario += valor;
    }

}
