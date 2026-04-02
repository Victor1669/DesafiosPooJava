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
public final class Tela2 extends JPanel {
    private final JPanel exerciciosContainer;

    private final ListMenu listMenu;
    
    private final JButton linkButton;

    public Tela2() {
        setLayout(new BorderLayout());

        // HEADER DA PÁGINA
        JLabel title = new JLabel("Exercícios com vários valores");
        title.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.add(title);
        header.setBackground(Color.darkGray);

        add(header, BorderLayout.NORTH);

        // LISTA DE NÚMEROS
        listMenu = new ListMenu();

        add(listMenu, BorderLayout.WEST);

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
        ExercicioPanel somaDois = new ExercicioPanel("Soma dois números", "2 valores");
        somaDois.getButton().addActionListener(rodarExercicioFacil("somaDois"));

        exerciciosContainer.add(somaDois);
    }

    void adicionarExerciciosMedios() {
        ExercicioPanel maiorNumero = new ExercicioPanel("Maior número", "Até 10 valores");
        maiorNumero.getButton().addActionListener(rodarExerciciosMedio("maiorNumero"));

        ExercicioPanel contaParesImpares = new ExercicioPanel("Conta pares ímpares", "Até 10 valores");
        contaParesImpares.getButton().addActionListener(rodarExerciciosMedio("contaParesImpares"));

        ExercicioPanel listaInversa = new ExercicioPanel("Lista inversa", "Até 10 valores");
        listaInversa.getButton().addActionListener(rodarExerciciosMedio("listaInversa"));
        
        ExercicioPanel mediaNumeros = new ExercicioPanel("Média e soma", "Até 10 valores");
        mediaNumeros.getButton().addActionListener(rodarExerciciosMedio("mediaNumeros"));
        
        ExercicioPanel mediaPonderada = new ExercicioPanel("Média ponderada", "3 valores");
        mediaPonderada.getButton().addActionListener(rodarExerciciosMedio("mediaPonderada"));
        
        ExercicioPanel somaPares = new ExercicioPanel("Soma pares", "0 a 100");
        somaPares.getButton().addActionListener(rodarExerciciosMedio("somaPares"));

        exerciciosContainer.add(maiorNumero);
        exerciciosContainer.add(contaParesImpares);
        exerciciosContainer.add(listaInversa);
        exerciciosContainer.add(mediaNumeros);
        exerciciosContainer.add(mediaPonderada);
        exerciciosContainer.add(somaPares);
    }

    ActionListener rodarExercicioFacil(String exercicioId) {
        return e -> {
            int[] valores = listMenu.getListValues();

            switch (exercicioId) {
                case "somaDois" ->
                    Exercicio1.executar(valores);
                case "maiorNumero" ->
                    Exercicio4.executar(valores);

                default ->
                    throw new AssertionError();
            }
        };
    }

    ActionListener rodarExerciciosMedio(String exercicioId) {
        return event -> {

            int[] valores = listMenu.getListValues();

            switch (exercicioId) {
                case "maiorNumero" ->
                    ComparaNumeros.executar(valores);
                case "contaParesImpares" ->
                    ContaParesImpares.executar(valores);
                case "listaInversa" ->
                    ListaInversa.executar(valores);
                case "mediaNumeros" ->
                    MediaNumeros.executar(valores);
                case "mediaPonderada" ->
                    MediaPonderada.executar(valores);
                case "somaPares" ->
                    SomaPares.executar();
                default ->
                    throw new AssertionError();
            }

        };
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
