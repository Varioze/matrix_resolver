package ui.btn;

import ui.panel.CalcPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class ResetButton extends JButton {

    public ResetButton(CalcPanel parent){
        super();
        this.setBorder(BorderFactory.createBevelBorder(0,Color.WHITE, Color.DARK_GRAY));
        this.setText("Reset");
        this.setFocusPainted(false);
        this.setFont(new Font(Font.MONOSPACED,Font.BOLD,16));
        this.setBackground(Color.LIGHT_GRAY);
        this.addActionListener((ActionEvent e) -> {
            parent.reset();
        });
    }
}
