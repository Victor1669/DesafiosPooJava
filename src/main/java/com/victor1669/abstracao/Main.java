package com.victor1669.abstracao;

public class Main {

    public static void main(String[] args) {
        Forma[] formas = new Forma[]{
            new Circulo("Circulo", 20),
            new Retangulo(20, 30, "Retangulo"),
            new Quadrado("Quadrado", 30)
        };

        for (Forma forma : formas) {
            forma.exibirInfo();
            forma.calcularArea();
            forma.calcularPerimetro();
        }
    }
}
