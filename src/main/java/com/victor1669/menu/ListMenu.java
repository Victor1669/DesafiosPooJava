package com.victor1669.menu;

import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.*;

import java.util.Arrays;

public class ListMenu extends JPanel {

    DefaultListModel listModel;
    JList list;
    JTextField campoValor;

    public ListMenu() {
        listModel = new DefaultListModel<>();

        // LISTA
        list = new JList(listModel);
        list.setPreferredSize(new Dimension(200, 250));
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.getSelectedIndex();

        // PARTE DE BAIXO
        JPanel parteBaixo = new JPanel();
        parteBaixo.setLayout(new GridLayout(3, 1));

        campoValor = new JTextField(8);
        campoValor.addActionListener(e -> adicionarNumero());

        JButton btnAdicionar = new JButton("Adicionar");
        btnAdicionar.addActionListener(e -> adicionarNumero());

        JButton btnRemover = new JButton("Remover");
        btnRemover.addActionListener(e -> removerNumero());

        parteBaixo.add(campoValor);
        parteBaixo.add(btnAdicionar);
        parteBaixo.add(btnRemover);

        setPreferredSize(new Dimension(200, 100));
        add(new JLabel("Variáveis:"));
        add(list);
        add(parteBaixo);
    }

    public void adicionarNumero() {
        try {
            if (listModel.getSize() >= 10) {
                JOptionPane.showMessageDialog(null, "Não é possível adicionar mais itens!");
                return;
            }
            int numero = Integer.parseInt(campoValor.getText());

            listModel.addElement(numero);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Digite um valor válido!");
        }
        campoValor.setText("");
        campoValor.requestFocus();
    }

    public void removerNumero() {
        int selectedItem = list.getSelectedIndex();

        if (selectedItem == -1) {
            JOptionPane.showMessageDialog(null, "Selecione uma variável antes!");
        } else {
            listModel.removeElementAt(selectedItem);
        }
    }

    public int[] getListValues() {

        int size = listModel.getSize();

        int[] listValues = new int[size];

        int count = 0;

        for (int i = 0; i < size; i++) {
            Object item = listModel.get(i);
            if (item != null) {
                listValues[count] = (int) item;
                count++;
            }
        }

        return Arrays.copyOf(listValues, count);

    }
}
