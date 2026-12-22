package ui.panel;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class LogPanel extends JPanel {


    //COMPONENT
    private final JTextArea queue_panel;

    public LogPanel(){
        super();
        this.setBackground(Color.DARK_GRAY);
        this.setPreferredSize(new Dimension(200,850));

        //BORDER
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);
        Border b0 = BorderFactory.createLineBorder(Color.WHITE,0);
        TitledBorder b = BorderFactory.createTitledBorder(b0,"Logs",0,0,new Font(Font.MONOSPACED,Font.PLAIN,16));
        b.setTitleColor(Color.GREEN);
        this.setBorder(b);
        //

        //CONTAINER
        this.queue_panel = new JTextArea();
        this.queue_panel.setBackground(Color.LIGHT_GRAY);
        this.queue_panel.setFocusable(false);
        this.queue_panel.setLineWrap(true);
        this.queue_panel.setWrapStyleWord(true);
        this.queue_panel.setFont(new Font(Font.MONOSPACED,Font.BOLD,16));
        JScrollPane cont = new JScrollPane(queue_panel);
        cont.setBorder(null);
        //

        this.add(cont,BorderLayout.CENTER);
    }

    public void add_log(String s){
        queue_panel.setText(queue_panel.getText() + '\n' + s);
    }

    public void reset(){
        this.queue_panel.setText("");
    }
}
