import java.awt.*;
import java.awt.event.*;

public class AWTAdapterAnonymousClass {
    public static void main(String[] args) {
        Frame frame = new Frame("Adapter and Anonymous Class");
        Label label = new Label("Close this window to exit.");
        label.setBounds(50, 60, 250, 30);

        frame.add(label);
        frame.setSize(350, 160);
        frame.setLayout(null);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}