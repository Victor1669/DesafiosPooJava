package com.victor1669.medio;

import javax.swing.JOptionPane;

public class ContaParesImpares {

    public static void executar(int[] numeros) {
        int numerosLength = numeros.length;

        int contaPares = 0;

        for (int i = 0; i < numerosLength; i++) {
            int numero = numeros[i];

            if (numero % 2 == 0) {
                contaPares += 1;
            }
        }

        int contaImpares = numerosLength - contaPares;

        JOptionPane.showMessageDialog(null, "Essa lista de " + numerosLength + " numeros possui " + contaPares + " numeros pares e "
                + contaImpares + " numeros impares.");
    }

}
