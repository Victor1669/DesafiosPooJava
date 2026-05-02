package com.victor1669.interfaces;

public class Bicicleta implements IVeiculo {

    private final String marca;
    private final String tipo;
    private double velocidade;
    private final double fatorAceleracao;

    public Bicicleta(String marca, String tipo, double fatorAceleracao) {
        this.marca = marca;
        this.tipo = tipo;
        this.fatorAceleracao = fatorAceleracao;
    }

    @Override
    public void acelerar() {
        this.velocidade += fatorAceleracao;
    }

    @Override
    public void frear() {
        this.velocidade -= fatorAceleracao;
    }

    @Override
    public void exibirInfo() {
        System.out.println("A bicicleta do tipo " + tipo + ", da marca " + marca + " esta andando a " + velocidade + " km/h.");
    }

}
