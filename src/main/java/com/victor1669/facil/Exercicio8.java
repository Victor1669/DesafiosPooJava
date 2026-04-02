package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio8 {

    public static void executar(double tempCelsius) {
        double tempFarenheit = tempCelsius * 1.8 + 32;

        JOptionPane.showMessageDialog(null, "Temperatura em Farenheit: \n" + tempFarenheit);
    }

}
