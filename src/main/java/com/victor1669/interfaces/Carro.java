package com.victor1669.interfaces;

public class Carro implements IVeiculo {

    String marca;
    String modelo;
    private double velocidade;
    double fatorAceleracao;

    public Carro(String marca, String modelo, double fatorAceleracao) {
        this.marca = marca;
        this.modelo = modelo;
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
        System.out.println("O carro da marca " + marca + ", do modelo " + modelo + " esta a " + velocidade + " km/h.");
    }

}
