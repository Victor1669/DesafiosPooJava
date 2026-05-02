package com.victor1669.interfaces;

public class Main {

    public static void main(String[] args) {
        IVeiculo[] veiculos = new IVeiculo[]{
            new Carro("Porsche", "teste", 10),
            new Moto("Motorola", 150, 20),
            new Bicicleta("Mountain Bike", "Mach 3", 5)
        };

        for (IVeiculo veiculo : veiculos) {
            veiculo.acelerar();
            veiculo.frear();
            veiculo.exibirInfo();
        }
    }
}
