import javax.swing.*;
import java.awt.*;
public class swingdemo {
    public static void main(String[]a) {
        SwingUtilities.invokeLater(()-> {
            JFrame f=new JFrame("Swing");JLabel l=new JLabel("Waiting for button click...");JButton b=new JButton("Click");b.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    l.setText("Button Clicked!");
                }
            });f.setLayout(new FlowLayout());f.add(l);f.add(b);f.setSize(350,120);f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setVisible(true);
        });
    }
}
