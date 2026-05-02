package com.victor1669.heranca;

public class Estagiario extends Funcionario {

    private final int horasTrabalhadas;

    public Estagiario(String nome, double salario, int horasTrabalhadas) {
        super(nome, salario);
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println(", Horas trabalhadas: " + horasTrabalhadas);
    }
    
    

}
