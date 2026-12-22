package ui.btn;

import ui.panel.MainPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class ManualButton extends JButton {

    private final MainPanel parent;

    public ManualButton(MainPanel parent){
        super();
        this.parent = parent;

        this.setBorder(BorderFactory.createBevelBorder(0,Color.WHITE, Color.DARK_GRAY));
        this.setText("Manual");
        this.setFocusPainted(false);
        this.setBackground(Color.LIGHT_GRAY);
        this.setFont(new Font(Font.MONOSPACED,Font.BOLD,16));
        this.addActionListener((ActionEvent e) -> {
            parent.show_panel(MainPanel.MANUAL);
        });
    }
}
