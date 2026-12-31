import java.awt.*;
import java.awt.event.*;
public class SimpleAWTExample {
    public static void main(String[]a) {
        Frame f=new Frame("AWT");
        Label l=new Label("Ready");
        Button b=new Button("Update");
        b.addActionListener(e->l.setText("Button Clicked!"));
        f.setLayout(new FlowLayout());
        f.add(l);
        f.add(b);
        f.setSize(300,120);
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });
        f.setVisible(true);
    }
}
