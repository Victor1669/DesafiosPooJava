package com.victor1669.menu;

import java.awt.*;
import java.awt.event.ActionListener;

import javax.swing.*;

import com.victor1669.facil.*;
import com.victor1669.medio.*;

/**
 *
 * @author victor1669
 */
public final class Tela1 extends JPanel {

    private final JTextField campoNumero;

    private final JPanel exerciciosContainer;
    
    private final JButton linkButton;

    public Tela1() {
        setLayout(new BorderLayout());

        // HEADER DA PÁGINA
        JLabel title = new JLabel("Exercícios de um valor");
        title.setForeground(Color.WHITE);
        campoNumero = new JTextField(20);

        JPanel header = new JPanel();
        header.add(title);
        header.add(campoNumero);
        header.setBackground(Color.darkGray);

        add(header, BorderLayout.NORTH);

        // BODY
        exerciciosContainer = new JPanel();
        exerciciosContainer.setBackground(Color.BLUE);
        adicionarExerciciosFaceis();
        adicionarExerciciosMedios();

        add(exerciciosContainer, BorderLayout.CENTER);

        // FOOTER
        linkButton = new JButton("Acessar outros exercícios");
        linkButton.setPreferredSize(new Dimension(0, 50));

        add(linkButton, BorderLayout.SOUTH);
    }

    public JButton getLinkButton() {
        return linkButton;
    }

    void adicionarExerciciosFaceis() {
        ExercicioPanel exercicio2 = new ExercicioPanel("Par ou ímpar", "Exercício 2");
        exercicio2.getButton().addActionListener(rodarExercicioFacil(2));
        
        ExercicioPanel exercicio3 = new ExercicioPanel("Maior de idade", "Exercício 3");
        exercicio3.getButton().addActionListener(rodarExercicioFacil(3));

        ExercicioPanel exercicio5 = new ExercicioPanel("Positivo ou negativo", "Exercício 5");
        exercicio5.getButton().addActionListener(rodarExercicioFacil(5));

        ExercicioPanel exercicio6 = new ExercicioPanel("Saudação", "Exercício 6");
        exercicio6.getButton().addActionListener(rodarExercicioFacil(6));

        ExercicioPanel exercicio7 = new ExercicioPanel("Dobro e triplo", "Exercício 7");
        exercicio7.getButton().addActionListener(rodarExercicioFacil(7));

        ExercicioPanel exercicio8 = new ExercicioPanel("Celsius Farenheit", "Exercício 8");
        exercicio8.getButton().addActionListener(rodarExercicioFacil(8));

        ExercicioPanel exercicio9 = new ExercicioPanel("Laço for", "Exercício 9");
        exercicio9.getButton().addActionListener(rodarExercicioFacil(9));

        ExercicioPanel exercicio10 = new ExercicioPanel("Laço while", "Exercício 10");
        exercicio10.getButton().addActionListener(rodarExercicioFacil(10));

        exerciciosContainer.add(exercicio2);
        exerciciosContainer.add(exercicio3);
        exerciciosContainer.add(exercicio5);
        exerciciosContainer.add(exercicio6);
        exerciciosContainer.add(exercicio7);
        exerciciosContainer.add(exercicio8);
        exerciciosContainer.add(exercicio9);
        exerciciosContainer.add(exercicio10);
    }

    void adicionarExerciciosMedios() {
        ExercicioPanel contaVogais = new ExercicioPanel("Conta Vogais", "Executar");
        contaVogais.getButton().addActionListener(rodarExerciciosMedio("contaVogais"));

        ExercicioPanel verificaPrimo = new ExercicioPanel("Verifica primo", "Executar");
        verificaPrimo.getButton().addActionListener(rodarExerciciosMedio("verificaPrimo"));

        ExercicioPanel tabuada = new ExercicioPanel("Tabuada", "Executar");
        tabuada.getButton().addActionListener(rodarExerciciosMedio("tabuada"));

        exerciciosContainer.add(contaVogais);
        exerciciosContainer.add(verificaPrimo);
        exerciciosContainer.add(tabuada);
    }

    ActionListener rodarExerciciosMedio(String exercicioId) {
        return e -> {
            String valorString = campoNumero.getText();

            switch (exercicioId) {
                case "contaVogais" -> ContaVogais.executar(valorString);
                case "verificaPrimo" -> Primo.executar(Integer.parseInt(valorString));
                case "tabuada" -> Tabuada.executar();
                default -> throw new AssertionError();
            }
        };
    }
    
    ActionListener rodarExercicioFacil(int numExercicio) {
        return e -> {
            String valorString = campoNumero.getText();

            switch (numExercicio) {
                case 2 -> Exercicio2.executar(Integer.parseInt(valorString));
                case 3 -> Exercicio3.executar(Integer.parseInt(valorString));
                case 5 -> Exercicio5.executar(Integer.parseInt(valorString));
                case 6 -> Exercicio6.executar(valorString);
                case 7 -> Exercicio7.executar(Integer.parseInt(valorString));
                case 8 -> Exercicio8.executar(Integer.parseInt(valorString));
                case 9 -> Exercicio9.executar();
                case 10 -> Exercicio10.executar();
                default -> throw new AssertionError();
            }
        };
    }
    // </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

}
