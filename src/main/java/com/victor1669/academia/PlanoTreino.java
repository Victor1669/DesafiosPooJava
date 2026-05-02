package com.victor1669.academia;

public class PlanoTreino {

    private String nome;
    private Boolean ativo;
    private TIPO_EXERCICIO tipoExercicio;

    public static int totalPlanosAtivos;

    public static enum TIPO_EXERCICIO {
        MUSCULACAO,
        FUNCIONAL,
        CARDIO,
        RESISTENCIA
    }

    public PlanoTreino(String nome, TIPO_EXERCICIO tipoExercicio) {
        this.nome = nome;
        this.tipoExercicio = tipoExercicio;
    }

    public void ativar(Aluno aluno) {
        int planosAtuais = aluno.getPlanosAtivos();
        double dinheiroAtual = aluno.getDinheiro();

        if (planosAtuais >= Academia.MAX_PLANOS_POR_ALUNO) {
            System.out.println("Limite em planos excedido!");
            return;
        }

        if (dinheiroAtual < Academia.MESNALIDADE_BASE) {
            System.out.println("Dinheiro insuficiente!");
            return;
        }

        aluno.setPlanosAtivos(planosAtuais + 1);
        aluno.setDinheiro(dinheiroAtual - Academia.MESNALIDADE_BASE);
        totalPlanosAtivos += 1;

        System.out.println("Plano de " + aluno.getNome() + " esta ativo.");
        this.ativo = true;
    }

    public void desativar(Aluno aluno) {
        int planosAtuais = aluno.getPlanosAtivos();

        if (planosAtuais <= 0) {
            System.out.println("O aluno nao possui planos ativos!");
            return;
        }

        totalPlanosAtivos -= 1;
        aluno.setPlanosAtivos(planosAtuais - 1);
        this.ativo = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public TIPO_EXERCICIO getTipoExercicio() {
        return tipoExercicio;
    }

    public void setTipoExercicio(TIPO_EXERCICIO tipoExercicio) {
        this.tipoExercicio = tipoExercicio;
    }
}
