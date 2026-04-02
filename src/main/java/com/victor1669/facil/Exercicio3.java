package com.victor1669.facil;

import javax.swing.JOptionPane;

public class Exercicio3 {

    public static void executar(int idade) {
        String mensagem = idade >= 18 ? "Maior" : "Menor";

        JOptionPane.showMessageDialog(null, mensagem + " de idade.");
    }
}
