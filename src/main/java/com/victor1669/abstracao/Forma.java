package com.victor1669.abstracao;

public abstract class Forma {
    protected String nome;
    
    protected abstract double calcularArea();
            
    protected abstract double calcularPerimetro();

    public Forma(String nome) {
        this.nome = nome;
    }
    
    public void exibirInfo(){
        System.out.println("Nome: " + nome);
    }
}
