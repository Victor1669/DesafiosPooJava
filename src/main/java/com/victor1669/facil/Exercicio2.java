package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio2 {

    public static void executar(int num) {
        String result = num % 2 == 0 ? "Par" : "Ímpar";

        JOptionPane.showMessageDialog(null, result);
    }
}
