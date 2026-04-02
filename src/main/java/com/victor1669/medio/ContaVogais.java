package com.victor1669.medio;

import javax.swing.JOptionPane;

public class ContaVogais {

    public static void executar(String palavra) {
        String[] letrasDaPlavra = palavra.split("");

        int quantidadeVogais = 0;

        for (int i = 0; i < letrasDaPlavra.length; i++) {
            String letra = letrasDaPlavra[i];

            Boolean isVowel = verificaVogal(letra);

            if (isVowel) {
                quantidadeVogais += 1;
            }
        }

        JOptionPane.showMessageDialog(null, "A palavra " + palavra + " possui " + quantidadeVogais + " vogais.");
    }

    static Boolean verificaVogal(String letra) {
        String letraMinuscula = letra.toLowerCase();

        switch (letraMinuscula) {
            case "a":
                return true;
            case "e":
                return true;
            case "i":
                return true;
            case "o":
                return true;
            case "u":
                return true;
            default:
                return false;
        }
    }
}
