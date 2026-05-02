package com.victor1669.interfaces;

public class Moto implements IVeiculo {

    private final String marca;
    private final double cilindrada;
    private double velocidade;
    private final double fatorAceleracao;

    public Moto(String marca, double cilindrada, double fatorAceleracao) {
        this.marca = marca;
        this.cilindrada = cilindrada;
        this.fatorAceleracao = fatorAceleracao;
    }

    @Override
    public void acelerar() {
        this.velocidade += 2 * fatorAceleracao;
    }

    @Override
    public void frear() {
        this.velocidade -= 2 * fatorAceleracao;
    }

    @Override
    public void exibirInfo() {
        System.out.println("A moto da marca " + marca + ", que possui " + cilindrada + " cilindradas esta a " + velocidade + " km/h.");
    }

}
