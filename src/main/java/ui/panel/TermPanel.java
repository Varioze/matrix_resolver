package ui.panel;

import language.MRExecution;
import language.MRValue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Arrays;
import java.util.Map;

import static java.awt.event.KeyEvent.VK_ENTER;

public class TermPanel extends JPanel{

    private MRExecution exec;

    //COMPONENT
    private final JTextArea term;

    private final JScrollPane term_container;

    private final JPanel info;

    private final CalcPanel parent;

    public TermPanel(CalcPanel parent){
        super();
        this.parent = parent;
        this.setBackground(Color.BLACK);
        this.setPreferredSize(new Dimension(600,300));
        this.exec = new MRExecution();
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);

        this.info = create_term_info();
        this.add(info,BorderLayout.NORTH);

        this.term = new JTextArea();
        this.term.setLineWrap(true);
        this.term.setFont(new Font(Font.MONOSPACED,Font.PLAIN,25));
        this.term.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY,5));
        this.term.setForeground(Color.BLACK);
        this.term.setBackground(Color.LIGHT_GRAY);

        this.term_container = new JScrollPane(term);
        this.term_container.setBorder(null);
        this.add(term_container,BorderLayout.CENTER);

    }

    private JPanel create_term_info(){
        JPanel cont = new JPanel();
        cont.setBackground(Color.DARK_GRAY);
        FlowLayout layout = new FlowLayout();
        layout.setAlignment(FlowLayout.LEFT);
        cont.setLayout(layout);

        JLabel txt = new JLabel("Terminal");
        txt.setFont(new Font(Font.MONOSPACED,Font.PLAIN,16));
        txt.setOpaque(false);
        txt.setForeground(Color.GREEN);
        cont.add(txt);

        JButton exec_btn = new JButton();
        exec_btn.setPreferredSize(new Dimension(80,30));
        exec_btn.addActionListener((ActionEvent e) -> {
            parent.add_log(this.exec.execute(term.getText()));
            this.term.setText("");
            parent.clear_screen();
            add_var_to_screen();
        });
        exec_btn.setFocusPainted(false);
        exec_btn.setBorder(BorderFactory.createBevelBorder(0,Color.WHITE, Color.DARK_GRAY));
        exec_btn.setBackground(Color.LIGHT_GRAY);
        exec_btn.setText("Execute ►");
        exec_btn.setFont(new Font(Font.MONOSPACED,Font.BOLD,14));
        cont.add(exec_btn);

        return cont;
    }

    private void add_var_to_screen(){
        for (String k : exec.get_cache().keySet()){
            System.out.println(Arrays.toString(exec.get_cache().keySet().toArray()));
            MRValue v = exec.get_from_cache(k);
            if (v != null){
                parent.add_to_screen(k,v);
            }
        }
    }

    public void reset(){
        this.exec = new MRExecution();
        this.term.setText("");
    }

}
