package ui.frame;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class MFrame extends JFrame {
    /**
     * width of the frame
     */
    public static final int FRAME_WIDTH = 800;
    /**
     * height of the frame
     */
    public static final int FRAME_HEIGHT = 950;

    public MFrame(){
        super("Matrix Resolver");
        this.setSize(FRAME_WIDTH,FRAME_HEIGHT);
        this.setMinimumSize(new Dimension(FRAME_WIDTH,FRAME_HEIGHT));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);

        URL url = getClass().getResource("/icon/matrix_resolver_icon.png");
        assert url != null;
        ImageIcon icon = new ImageIcon(url);
        this.setIconImage(icon.getImage());
    }
}
