import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingSampleApp {

    public static void main(String[] args) {
        // Create a new frame
        JFrame frame = new JFrame("Swing Sample Application");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Create label
        JLabel label = new JLabel("Enter your name: ");

        // Create text field
        JTextField textField = new JTextField(15);

        // Create button
        JButton button = new JButton("Greet");

        // Label to display output
        JLabel outputLabel = new JLabel();

        // Add action listener to button
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = textField.getText();
                if (name.isEmpty()) {
                    outputLabel.setText("Please enter your name!");
                } else {
                    outputLabel.setText("Hello, " + name + "!");
                }
            }
        });

        // Add components to frame
        frame.add(label);
        frame.add(textField);
        frame.add(button);
        frame.add(outputLabel);

        // Make frame visible
        frame.setVisible(true);
    }
}
