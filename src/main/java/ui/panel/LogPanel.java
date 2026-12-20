package ui.panel;

import javax.swing.*;
import java.awt.*;

public class LogPanel extends JPanel {


    //COMPONENT
    private final JTextArea queue_panel;

    public LogPanel(){
        super();
        this.setBackground(Color.WHITE);
        this.setPreferredSize(new Dimension(200,850));
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);
        //this.setBorder(BorderFactory.createBevelBorder(0));

        this.queue_panel = new JTextArea();
        this.queue_panel.setFocusable(false);
        this.queue_panel.setLineWrap(true);
        this.queue_panel.setWrapStyleWord(true);
        this.queue_panel.setFont(new Font(Font.MONOSPACED,Font.BOLD,12));
        BoxLayout lay = new BoxLayout(queue_panel,BoxLayout.Y_AXIS);
        queue_panel.setLayout(lay);

        JScrollPane cont = new JScrollPane(queue_panel);

        this.add(cont,BorderLayout.CENTER);
    }

    public void add_log(String s){
        queue_panel.setText(queue_panel.getText() + '\n' + s);
    }
}
