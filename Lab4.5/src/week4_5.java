import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;


public class week4_5 {

    public static void main(String[]args){


        JFrame f = new JFrame();
        f.setLayout(new FlowLayout());
        f.setTitle("Easy Math Quiz");
        f.setSize(500,250);
        f.getContentPane().setBackground(Color.blue);

        JLabel l1 = new JLabel(" = ");
        JLabel lOp = new JLabel();

        Random r = new Random();
        int num1 = r.nextInt(10);
        int num2 = r.nextInt(10);

        String[] ops = { "+", "-", "*" };
        String op = ops[r.nextInt(3)];

        JTextField ans = new JTextField(5);
        JButton b1 = new JButton("Check");

        JLabel l3 = new JLabel("" + num1);
        JLabel l4 = new JLabel("" + num2);
        JLabel l5 = new JLabel();


        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int user = Integer.parseInt(ans.getText());
                int correct = 0;

                if (op.equals("+")) correct = num1 + num2;
                else if (op.equals("-")) correct = num1 - num2;
                else if (op.equals("*")) correct = num1 * num2;


                String str1 = ans.getText();
                int ans = Integer.parseInt(str1);


                if (user == correct)
                    l5.setText("Excellent!");
                else
                    l5.setText("Fail (Answer = " + correct + ")");


            }
        });

        lOp.setText(" " + op + " ");


        f.add(l3);
        f.add(lOp);
        f.add(l4);
        f.add(l1);
        f.add(ans);
        f.add(b1);
        f.add(l5);

        f.setVisible(true);

    }

}
