package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio5 {

    public static void executar(int num) {
        String result = num > 0 ? "Positivo" : num != 0 ? "Negativo" : "O numero deve ser difernete de zero!";

        JOptionPane.showMessageDialog(null,result);
    }

}
