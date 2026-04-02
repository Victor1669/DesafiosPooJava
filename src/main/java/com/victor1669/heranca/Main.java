package com.victor1669.heranca;

public class Main {

    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Funcionario", 2000);
        funcionario.exibirInfo();
        
        System.out.println();
        
        Funcionario gerente = new Gerente("Gerente", 4000, 400);
        gerente.exibirInfo();
        
        Funcionario estagiario = new Estagiario("Estagiario", 1000, 70);
        estagiario.exibirInfo();
    }

}
