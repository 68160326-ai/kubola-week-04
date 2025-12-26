import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class week4_2 {

    public static void main(String[]args){
        JFrame f = new JFrame();
        f.setTitle("Hello Program: Yodsawadee Tumsit 68160326 n47.");

        JLabel l1 = new JLabel();
        l1.setText("Enter your name : ");

        JTextField t1 = new JTextField(5);

        JButton b1 = new JButton();

        JLabel l2 = new JLabel();

        b1.setText("Send");
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String str = t1.getText();
                l2.setText("Hello " + str );
            }
        });

        f.add(l1);
        f.add(t1);
        f.add(b1);
        f.add(l2);
        f.setSize(500,250);
        f.setVisible(true);
        f.setLayout(new FlowLayout());

    }

}
