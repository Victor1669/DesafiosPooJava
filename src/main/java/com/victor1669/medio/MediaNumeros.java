package com.victor1669.medio;

import javax.swing.JOptionPane;

public class MediaNumeros {

    public static void executar(int[] numeros) {
        double soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            int numero = numeros[i];

            soma += numero;
        }

        double media = soma / numeros.length;

        JOptionPane.showMessageDialog(null, "Soma: " + soma + "\nMédia: " + media);

    }
}
