package ui.panel;

import language.MRExecution;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import static java.awt.event.KeyEvent.VK_ENTER;

public class TermPanel extends JPanel{

    private final MRExecution exec;

    //COMPONENT
    private final JTextArea term;

    private final JScrollPane term_container;

    private final JLabel info;

    public TermPanel(){
        super();
        this.setBackground(Color.BLACK);
        this.exec = new MRExecution();
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);

        this.info = new JLabel("cxddcx");
        this.info.setOpaque(true);
        this.info.setFocusable(false);
        this.info.setBackground(Color.PINK);
        this.add(info,BorderLayout.NORTH);

        this.term = new JTextArea();
        this.term.setLineWrap(true);
        this.term.setFont(new Font(Font.SERIF,Font.PLAIN,25));
        this.term.setBackground(Color.RED);

        this.term_container = new JScrollPane(term);
        this.add(term_container,BorderLayout.CENTER);

    }

}
