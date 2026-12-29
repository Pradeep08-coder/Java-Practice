import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingEventHandling {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Event Handling");
            JLabel label = new JLabel("Click the button", SwingConstants.CENTER);
            JButton button = new JButton("Click Me");

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    label.setText("Button clicked!");
                }
            });

            frame.setLayout(new BorderLayout());
            frame.add(label, BorderLayout.CENTER);
            frame.add(button, BorderLayout.SOUTH);
            frame.setSize(350, 180);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}