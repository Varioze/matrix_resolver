package ui.panel;

import ui.frame.MFrame;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

import static java.awt.GridBagConstraints.*;

public class CalcPanel extends JPanel {

    private final MainPanel parent;

    /*
        0,0btn     0,1btn
        1,0log     1,1screen
        2,1log     2,2term
     */
    public CalcPanel(MainPanel parent){
        super();
        this.parent = parent;

        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints gbc;
        this.setLayout(layout);

        //=======ScreenPanel========
        gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = BOTH;
        gbc.weightx = 1;
        gbc.weighty = 0.4;

        this.add(new ScreenPanel(),gbc);
        //=========LogPanel=========
        gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 2;
        gbc.fill = BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;

        this.add(new LogPanel(),gbc);
        //=========TermPanel========
        gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = BOTH;
        gbc.weightx = 0;
        gbc.weighty = 0.4;

        this.add(new TermPanel(),gbc);
        //===ButtonContainerPanel===
        gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = BOTH;
        gbc.weightx = 0;
        gbc.weighty = 0.1;

        this.add(new ButtonContainerPanel(),gbc);
    }

    public void debug(){
    }
}
