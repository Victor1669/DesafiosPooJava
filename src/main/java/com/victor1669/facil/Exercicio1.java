package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio1 {

    public static void executar(int[] numeros) {
        try {
            int num1 = numeros[0];
            int num2 = numeros[1];

            System.out.println("Soma: " + (num1 + num2));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Está faltando números!");
        }
    }
}
