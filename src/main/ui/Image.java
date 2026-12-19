package ui;

import javax.swing.*;

public class Image extends JFrame {
    
    public Image() {
        ImageIcon image = new ImageIcon("src/resources/openFridge.gif");
        JLabel label1 = new JLabel();

        label1.setIcon(image);

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.add(label1);
        frame.setSize(500,500);
    }
}
