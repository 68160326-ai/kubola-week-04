import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class week4_4 {

    public static void main(String[]args){

        JFrame f = new JFrame();
        f.setLayout(new FlowLayout());
        f.setTitle("Grading program 68160326 Yodsawadee Tumsit n47");
        f.setSize(500,250);

        JLabel l1 = new JLabel();
        JTextField mid = new JTextField(5);
        JTextField fin = new JTextField(5);
        JTextField hmw = new JTextField(5);
        JButton b1 = new JButton("Grade");

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String str1 = mid.getText();
               String str2 = fin.getText();
               String str3 = hmw.getText();

               int mid = Integer.parseInt(str1);
                int fin = Integer.parseInt(str2);
                int hmw = Integer.parseInt(str3);
                
                int a = mid + fin + hmw;
                char grade;
                
                if(a >= 80){
                     grade = 'A' ;
                } else if (a >=70 ) {
                    grade = 'B';
                }else if (a >=60) {
                    grade = 'C';
                }else if (a >=50 ) {
                    grade = 'D';
                }else{
                    grade = 'F';
                }

                l1.setText("" + grade);

            }
        });


        f.add(mid);
        f.add(fin);
        f.add(hmw);
        f.add(b1);
        f.add(l1);
        f.setVisible(true);
    }

}
