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

        this.addActionListener((ActionEvent e) -> {
            parent.show_panel(MainPanel.MANUAL);
        });
    }
}
