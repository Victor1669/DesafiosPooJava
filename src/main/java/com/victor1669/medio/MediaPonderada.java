package com.victor1669.medio;

import javax.swing.JOptionPane;

public class MediaPonderada {

    public static void executar(int[] notas) {
        double nota1 = notas[0];
        double nota2 = notas[1];
        double nota3 = notas[2];

        double mediaPonderada = calculaMediaPonderada(nota1, nota2, nota3);

        JOptionPane.showMessageDialog(null, "Média: " + mediaPonderada);
    }

    static double calculaMediaPonderada(double nota1, double nota2, double nota3) {
        double notaComPeso1 = nota1 * 2;
        double notaComPeso2 = nota2 * 3;
        double notaComPeso3 = nota3 * 5;

        return (notaComPeso1 + notaComPeso2 + notaComPeso3) / 10;
    }
}
