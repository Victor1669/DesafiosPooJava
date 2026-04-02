package com.victor1669.polimorfismo;

public class Carro extends Transporte {
    @Override
    public void mover() {
        System.out.println("O carro está andando pelas ruas.");
    }
}
