package com.library.ui;

import javax.swing.JFrame;
import javax.swing.ImageIcon;

public class MainFrame extends JFrame {
    public MainFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setVisible(true);

        ImageIcon image = new ImageIcon("LOGO.png");
        setIconImage(image.getImage());
    }
}
