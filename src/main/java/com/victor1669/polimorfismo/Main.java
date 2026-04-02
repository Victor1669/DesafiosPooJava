package com.victor1669.polimorfismo;

public class Main {
    public static void main(String[] args) {
        Transporte transporte = new Transporte();
        
        Carro carro = new Carro();
        Bicicleta bicicleta = new Bicicleta();
        Aviao aviao = new Aviao();
        
        transporte.mover();
        
        carro.mover();
        bicicleta.mover();
        aviao.mover();
        
    }
}
