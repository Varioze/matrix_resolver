package ui.panel;

import language.MRValue;
import ui.frame.MFrame;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

import static java.awt.GridBagConstraints.*;

public class CalcPanel extends JPanel {

    private final MainPanel parent;

    //COMPONENTS
    private final ButtonContainerPanel button_cont_panel;
    private final TermPanel term_panel;
    private final LogPanel log_panel;
    private final ScreenPanel screen_panel;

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
        this.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY,15));
        this.setBackground(Color.DARK_GRAY);

        //=========LogPanel=========
        gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridheight = 2;
        gbc.fill = BOTH;
        gbc.weightx = 0.3;
        gbc.weighty = 0;

        this.log_panel = new LogPanel();
        this.add(log_panel,gbc);
        //=========TermPanel========
        gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.fill = BOTH;
        gbc.weightx = 0.7;
        gbc.weighty = 0.3;

        this.term_panel = new TermPanel(this);
        this.add(term_panel,gbc);

        //=======ScreenPanel========
        gbc = new GridBagConstraints();
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = BOTH;
        gbc.weightx = 0;
        gbc.weighty = 0.8;

        this.screen_panel = new ScreenPanel();
        this.add(screen_panel,gbc);

        //===ButtonContainerPanel===
        gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.fill = BOTH;
        gbc.weightx = 0;
        gbc.weighty = 0.1;

        this.button_cont_panel = new ButtonContainerPanel(parent,this);
        this.add(button_cont_panel,gbc);
    }

    public void debug(){
    }

    public void reset(){
        term_panel.reset();
        screen_panel.reset();
        log_panel.reset();
    }

    public void add_log(String s){
        this.log_panel.add_log(s);
    }

    public void add_to_screen(String k, MRValue v){
        screen_panel.add_var_to_screen(k,v);
    }

    public void clear_screen(){
        screen_panel.clear_screen();
    }
}
