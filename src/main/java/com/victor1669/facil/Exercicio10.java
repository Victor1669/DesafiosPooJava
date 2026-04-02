package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio10 {

    public static void executar() {
        int index = 1;

        String result = "[";

        int length = 50;

        while (index <= length) {
            result += index + (index == length ? "" : ", ");
            index++;
        }

        result += "]";

        JOptionPane.showMessageDialog(null, result);
    }

}
