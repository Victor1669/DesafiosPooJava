package com.victor1669.medio;

import javax.swing.JOptionPane;

public class ComparaNumeros {

    public static void executar(int[] numeros) {
        int result = 0;

        for (int i = 0; i < numeros.length; i++) {
            int numeroAtual = numeros[i];

            if (result < numeroAtual) {
                result = numeroAtual;
            }
        }

        JOptionPane.showMessageDialog(null, "O maior número é: " + result);
    }
}
