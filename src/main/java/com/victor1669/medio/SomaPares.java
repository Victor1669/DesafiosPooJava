package com.victor1669.medio;

import javax.swing.JOptionPane;

public class SomaPares {
    public static void executar() {
        int result = 0;
        
        for (int i = 1; i <= 100; i++) {
            if(i % 2 == 0){
                result += i;
            }
        }
        
        JOptionPane.showMessageDialog(null, "Soma dos pares de 0 a 100: " + result);
    }
}
