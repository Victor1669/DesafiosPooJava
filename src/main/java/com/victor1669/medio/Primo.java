package com.victor1669.medio;

import javax.swing.JOptionPane;

public class Primo {

    public static void executar(int numero) {
        Boolean isPrime = true;
        
        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                System.out.println("Numero que ele e divisivel: " + i);
                isPrime = false;
                break;
            }
        }
        JOptionPane.showMessageDialog(null, isPrime ? "E primo!" : "Nao e primo");
    }

}
