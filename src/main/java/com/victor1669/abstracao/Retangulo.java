package com.victor1669.abstracao;

public class Retangulo extends Forma {

    double largura;
    double altura;

    public Retangulo(double largura, double altura, String nome) {
        super(nome);
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    protected double calcularArea() {
        System.out.println("Area: " + largura * altura);
        return largura * altura;
    }

    @Override
    protected double calcularPerimetro() {
        double perimetro = 2 * largura + 2 * altura;
        System.out.println("Perimetro: " + perimetro);
        return perimetro;
    }

}
