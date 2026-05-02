package com.victor1669.academia;

public class Academia {

    static final int MAX_PLANOS_POR_ALUNO = 3;
    static final double MESNALIDADE_BASE = 120.0;

    public static void main(String[] args) {
        PlanoTreino plano1 = new PlanoTreino("Treino A", PlanoTreino.TIPO_EXERCICIO.MUSCULACAO);
        PlanoTreino plano2 = new PlanoTreino("Treino B", PlanoTreino.TIPO_EXERCICIO.CARDIO);
        PlanoTreino plano3 = new PlanoTreino("Treino C", PlanoTreino.TIPO_EXERCICIO.FUNCIONAL);
        PlanoTreino plano4 = new PlanoTreino("Treino D", PlanoTreino.TIPO_EXERCICIO.RESISTENCIA);
        
        Aluno aluno1 = new Aluno("Victor", 19, 300);

        System.out.println("Planos: " + PlanoTreino.totalPlanosAtivos);

        plano1.desativar(aluno1);
        plano1.ativar(aluno1);
        plano2.ativar(aluno1);
        plano3.ativar(aluno1);
        plano4.ativar(aluno1);

        aluno1.apresentar();

        System.out.println("Planos: " + PlanoTreino.totalPlanosAtivos);

        Funcionario gerente = new Gerente("Gerente", 10000);
        gerente.calcularBonus();

        Funcionario instrutor = new Instrutor("Instrutor", 3000);
        instrutor.calcularBonus();
        instrutor.processarPagamento(100);
    }
}
