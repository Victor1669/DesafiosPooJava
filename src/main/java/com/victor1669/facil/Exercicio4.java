package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio4 {

    public static void executar(int[] numeros) {
        try {
            int num1 = numeros[0];
            int num2 = numeros[1];
            int num3 = numeros[2];

            int maiorNumero = (num1 > num2 && num1 > num3) ? num1
                    : (num2 > num3) ? num2
                            : num3;

            JOptionPane.showMessageDialog(null, "O maior numero e: " + maiorNumero);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Está faltando números!");
        }
    }

}
