package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio9 {

    public static void executar() {
        String result = "[";

        int length = 10;

        for (int i = 1; i <= length; i++) {
            result += i + (i == length ? "" : ", ");
        }

        result += "]";

        JOptionPane.showMessageDialog(null, result);
    }

}
