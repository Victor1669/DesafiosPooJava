package com.victor1669.medio;

import javax.swing.JOptionPane;

public class Tabuada {

    public static void executar() {
        String result = "[";

        int lengthX = 10;
        int lengthY = 10;

        lacoTabuada:
        for (int i = 1; i <= lengthX; i++) {

            for (int j = 1; j <= lengthY; j++) {
                Boolean isEnded = i == lengthX && j == lengthY;

                result += i * j + (isEnded ? "" : ", ");

                if (isEnded) {

                    break lacoTabuada;
                }
            }

            result += "\n";
        }

        result += "]";

        JOptionPane.showMessageDialog(null, result);
    }

}
