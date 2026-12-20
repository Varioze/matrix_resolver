package ui.panel;

import javax.swing.*;
import java.awt.*;

public class MainPanel extends JPanel {
    //====CONST====
    public static final String CALC = "CALC";

    public static final String MANUAL = "MANUAL";


    //UI
    private final CalcPanel calc_panel;

    public MainPanel(){
        super();
        CardLayout layout = new CardLayout();
        this.setLayout(layout);

        this.calc_panel = new CalcPanel(this);
        this.add(calc_panel,CALC);

    }

    public void show_panel(String name){
        CardLayout card_layout = (CardLayout) this.getLayout();
        card_layout.show(this,name);
    }

    public void debug(){
        calc_panel.debug();
    }
}
