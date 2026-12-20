package ui.panel;

import language.MRValue;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.Map;

public class ScreenPanel extends JPanel {

    private final JPanel card_container;

    public ScreenPanel(){
        super();
        this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(600,400));
        this.setBorder(BorderFactory.createBevelBorder(0));
        this.setFocusable(false);
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);

        this.card_container = new JPanel();
        this.card_container.setLayout(new GridLayout(4,4));
        this.add(card_container,BorderLayout.CENTER);

    }

    public void add_var_to_screen(String k,MRValue v){
        JPanel cont = new JPanel();
        BorderLayout layout = new BorderLayout();
        cont.setLayout(layout);

        JLabel var_name = new JLabel(k);
        var_name.setOpaque(true);
        var_name.setBackground(Color.DARK_GRAY);
        var_name.setForeground(Color.WHITE);
        cont.add(var_name,BorderLayout.NORTH);

        JTextPane display = new JTextPane();
        display.setFocusable(false);
        display.setText(v.v().toString());

        cont.add(new JScrollPane(display),BorderLayout.CENTER);

        this.card_container.add(k,cont);
        this.updateUI();
    }

    public void clear_screen(){
        card_container.removeAll();
    }
}
