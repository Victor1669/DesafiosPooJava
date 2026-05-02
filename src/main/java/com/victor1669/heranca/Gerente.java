package com.victor1669.heranca;

public class Gerente extends Funcionario {
    private final double bonus;
    
    
    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println(", Bonus: " + bonus);
    }
}
