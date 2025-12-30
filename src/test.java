import javax.swing.*;
import java.awt.*;

public class test {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Test");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
//        JButton button = new JButton("Press");
//        frame.getContentPane().add(button);

        JPanel panel = new JPanel();
        JButton start = new JButton("start");
        JButton stop = new JButton("stop");

        panel.add(start);
        panel.add(stop);

        frame.getContentPane().add(BorderLayout.NORTH, panel);
        frame.setVisible(true);
    }
}
