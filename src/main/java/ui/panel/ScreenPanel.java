package ui.panel;

import language.MRValue;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.util.Arrays;
import java.util.Map;

public class ScreenPanel extends JPanel {

    private final JPanel card_container;

    public ScreenPanel(){
        super();
        this.setBackground(Color.DARK_GRAY);
        this.setPreferredSize(new Dimension(600,400));

        Border b0 = BorderFactory.createLineBorder(Color.WHITE,0);
        TitledBorder b = BorderFactory.createTitledBorder(b0,"Screen",0,0,new Font(Font.MONOSPACED,Font.PLAIN,16));
        b.setTitleColor(Color.GREEN);
        this.setBorder(b);

        this.setFocusable(false);
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);

        this.card_container = new JPanel();
        this.card_container.setBackground(Color.LIGHT_GRAY);
        this.card_container.setLayout(new GridLayout(4,4));
        this.add(card_container,BorderLayout.CENTER);

    }

    public void add_var_to_screen(String k,MRValue v){
        JPanel cont = new JPanel();
        BorderLayout layout = new BorderLayout();
        cont.setLayout(layout);
        cont.setBackground(Color.DARK_GRAY);

        JTextPane display = new JTextPane();
        display.setFocusable(false);
        display.setEditable(false);
        display.setBackground(Color.LIGHT_GRAY);
        display.setForeground(Color.BLACK);
        display.setText(v.v().toString());

        JScrollPane p = new JScrollPane(display);
        p.setBackground(Color.DARK_GRAY);
        Border b0 = BorderFactory.createLineBorder(Color.LIGHT_GRAY,0);
        TitledBorder b = BorderFactory.createTitledBorder(b0,k,0,0,new Font(Font.MONOSPACED,Font.PLAIN,16));
        b.setTitleColor(Color.GREEN);
        p.setBorder(b);

        cont.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY,5));
        cont.add(p,BorderLayout.CENTER);

        this.card_container.add(k,cont);
        this.updateUI();
    }

    public void clear_screen(){
        card_container.removeAll();
    }
}
