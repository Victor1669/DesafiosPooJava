package com.victor1669.abstracao;

public class Quadrado extends Forma {

    double lado;

    public Quadrado(String nome, double lado) {
        super(nome);
        this.lado = lado;
    }

    @Override
    protected double calcularArea() {
        double area = lado * lado;
        System.out.println("Area: " + area);
        return area;
    }

    @Override
    protected double calcularPerimetro() {
        System.out.println("Perimetro: " + lado * 4);
        return lado * 4;
    }

}
