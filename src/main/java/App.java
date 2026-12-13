import ui.frame.MFrame;
import ui.panel.MainPanel;

import javax.swing.*;

public class App {

    public static void main(String[] args){
        MFrame frame = new MFrame();
        MainPanel mp = new MainPanel();
        frame.add(mp);
        frame.setVisible(true);
        SwingUtilities.invokeLater(mp::debug);


    }
}
