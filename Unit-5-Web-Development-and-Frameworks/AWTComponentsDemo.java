import java.awt.*;
import java.awt.event.*;

public class AWTComponentsDemo {
    public static void main(String[] args) {
        Frame frame = new Frame("AWT Components");
        Panel panel = new Panel(new GridLayout(4, 2, 8, 8));

        TextField name = new TextField();
        Checkbox java = new Checkbox("Java");
        Choice course = new Choice();
        course.add("CSE");
        course.add("IT");
        course.add("ECE");
        Button submit = new Button("Submit");
        Label result = new Label("Enter details");

        panel.add(new Label("Name:"));
        panel.add(name);
        panel.add(new Label("Course:"));
        panel.add(course);
        panel.add(java);
        panel.add(submit);
        panel.add(result);

        submit.addActionListener(e ->
            result.setText("Hello, " + name.getText())
        );

        frame.add(panel);
        frame.setSize(380, 220);
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}