package ui.frame;

import javax.swing.*;

public class Frame extends JFrame {
    /**
     * width of the frame
     */
    public static final int FRAME_WIDTH = 800;
    /**
     * height of the frame
     */
    public static final int FRAME_HEIGHT = 950;

    public Frame(){
        super("Matrix Resolver");
        this.setSize(FRAME_WIDTH,FRAME_HEIGHT);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
    }
}
