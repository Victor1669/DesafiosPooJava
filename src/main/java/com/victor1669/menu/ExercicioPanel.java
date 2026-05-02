package com.victor1669.menu;

import javax.swing.*;
import java.awt.*;

public class ExercicioPanel extends JPanel {
    private final JLabel label;
    private final JButton button;

    public ExercicioPanel(String labelText, String buttonText) {
        final int PANEL_WIDTH = 150;
        final int PANEL_HEIGHT = 80;
        final int COMPONENT_MARGIN = 10;
        final int COMPONENT_WIDTH = PANEL_WIDTH - (2 * COMPONENT_MARGIN);
        final int BUTTON_HEIGHT = 25;
        final int BUTTON_Y_POSITION = PANEL_HEIGHT - COMPONENT_MARGIN - BUTTON_HEIGHT;

        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setLayout(null);

        label = new JLabel(labelText);
        label.setForeground(Color.BLACK);
        label.setBounds(COMPONENT_MARGIN, COMPONENT_MARGIN, COMPONENT_WIDTH, 21);

        button = new JButton(buttonText);
        button.setBounds(COMPONENT_MARGIN, BUTTON_Y_POSITION, COMPONENT_WIDTH, BUTTON_HEIGHT);

        add(label);
        add(button);
    }

    public JButton getButton() {
        return button;
    }
}