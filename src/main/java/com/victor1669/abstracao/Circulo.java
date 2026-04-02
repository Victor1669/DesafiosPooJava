package com.victor1669.abstracao;

public class Circulo extends Forma {

    double raio;

    public Circulo(String nome, double raio) {
        super(nome);
        this.raio = raio;
    }

    @Override
    protected double calcularArea() {
        System.out.println("Área: " + Math.PI * raio * raio);
        return Math.PI * raio * raio;
    }

    @Override
    protected double calcularPerimetro() {
        System.out.println("Perímetro: " + Math.PI * 2 * raio);
        return Math.PI * 2 * raio;
    }

}
