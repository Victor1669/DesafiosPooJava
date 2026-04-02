package com.victor1669.medio;

import javax.swing.JOptionPane;

public class ListaInversa {

    public static void executar(int[] numeros) {

        int numerosLength = numeros.length;

        String result = "[";

        for (int i = 0; i < numerosLength; i++) {
            int numeroAtual = numeros[numerosLength - 1 - i];

            result += numeroAtual + (i == numerosLength - 1 ? "" : ", ");
        }
        
        result += "]";

        JOptionPane.showMessageDialog(null, result);
    }
}
