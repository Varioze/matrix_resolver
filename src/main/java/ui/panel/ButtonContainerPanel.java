package ui.panel;

import ui.btn.ManualButton;
import ui.btn.ResetButton;

import javax.swing.*;
import java.awt.*;

public class ButtonContainerPanel extends JPanel {

    //COMPONENTS
    private final ManualButton mnl;

    private final ResetButton rst;

    public ButtonContainerPanel(MainPanel parent){
        super();
        this.setBackground(Color.LIGHT_GRAY);
        this.setPreferredSize(new Dimension(800,100));
        GridLayout layout = new GridLayout(1,6,25,0);
        this.setLayout(layout);

        this.mnl = new ManualButton(parent);
        this.rst = new ResetButton();
        for (int i = 0; i < 4; i++) {
            this.add(new JButton());
        }

        this.add(mnl);
        this.add(rst);
    }
}
