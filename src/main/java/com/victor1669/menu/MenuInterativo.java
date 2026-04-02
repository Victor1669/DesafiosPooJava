package com.victor1669.menu;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JPanel;

/**
 *
 * @author victor
 */
public class MenuInterativo extends javax.swing.JFrame {

    Tela1 tela1;
    Tela2 tela2;

    public MenuInterativo() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Menu interativo");

        CardLayout cardLayout = new CardLayout();
        JPanel container = new JPanel(cardLayout);

        tela1 = new Tela1();
        tela2 = new Tela2();

        container.add(tela1, "TELA1");
        container.add(tela2, "TELA2");

        tela1.getLinkButton().addActionListener(e -> cardLayout.show(container, "TELA2"));
        tela2.getLinkButton().addActionListener(e -> cardLayout.show(container, "TELA1"));

        getContentPane().setLayout(new BorderLayout());
        add(container, BorderLayout.CENTER);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(900, 500));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 918, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 497, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new MenuInterativo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
