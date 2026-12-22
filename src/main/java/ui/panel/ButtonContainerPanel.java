package ui.panel;

import ui.btn.ManualButton;
import ui.btn.ResetButton;

import javax.swing.*;
import java.awt.*;

public class ButtonContainerPanel extends JPanel {

    //COMPONENTS
    private final ManualButton mnl;

    private final ResetButton rst;

    public ButtonContainerPanel(MainPanel mp,CalcPanel calc){
        super();
        this.setBackground(Color.DARK_GRAY);
        this.setPreferredSize(new Dimension(800,100));
        GridLayout layout = new GridLayout(1,6,10,0);
        this.setLayout(layout);
        this.mnl = new ManualButton(mp);
        this.rst = new ResetButton(calc);

        this.add(mnl);
        this.add(rst);
    }
}
