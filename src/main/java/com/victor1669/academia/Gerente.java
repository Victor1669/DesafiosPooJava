package com.victor1669.academia;

public class Gerente extends Funcionario {

    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    @Override
    public void calcularBonus() {
        System.out.println("Nome: " + nome + "; Bonus: " + salario / 10);
    }

    @Override
    public void processarPagamento(double valor) {
        this.salario += valor;
    }

}
