import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class week4_3 {
    public static void main(String[] args) {

        JFrame f = new JFrame();
        f.setLayout(new BorderLayout());
        f.setSize(500,250);
        f.setTitle("Hello Program: Yodsawadee Tumsit 68160326 n47.");

        JPanel p1 = new JPanel();
        p1.setBackground(Color.blue);

        JPanel p2 = new JPanel();
        p2.setBackground(Color.white);

        JLabel l1 = new JLabel("Enter your name : ");
        JTextField t1 = new JTextField(10);
        JButton b1 = new JButton("Send");
        JLabel l2 = new JLabel();

        b1.addActionListener(e -> {
            String str = t1.getText();
            l2.setText("Hello " + str);
        });

        p1.add(l1);
        p1.add(t1);
        p1.add(b1);

        p2.add(l2);

        f.add(p1, BorderLayout.CENTER);
        f.add(p2, BorderLayout.SOUTH);

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
