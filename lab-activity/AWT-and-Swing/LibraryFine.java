import javax.swing.*;
import java.awt.*;
public class LibraryFine {
    public static void main(String[]a) {
        SwingUtilities.invokeLater(()-> {
            JFrame f=new JFrame("Library Fine");JTextField id=new JTextField(10),title=new JTextField(10),days=new JTextField(5);JLabel result=new JLabel("Fine: Rs. 0");JButton b=new JButton("Calculate");JPanel p=new JPanel(new GridLayout(4,2,5,5));p.add(new JLabel("Book ID"));p.add(id);p.add(new JLabel("Title"));p.add(title);p.add(new JLabel("Days overdue"));p.add(days);p.add(b);p.add(result);b.addActionListener(e-> {
                try {
                    int d=Integer.parseInt(days.getText());int fine=d<=0?0:d<=5?d:d<=10?5+2*(d-5):15+5*(d-10);result.setText("Fine: Rs. "+fine);
                }
                catch(NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f,"Enter valid days","Input error",JOptionPane.ERROR_MESSAGE);
                }
            });f.add(p);f.pack();f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);f.setVisible(true);
        });
    }
}
