import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends Frame implements ActionListener {

    TextField textField;          // To display input/result
    String operator = "";         // Current operator
    double num1 = 0;              // First operand
    boolean isNewInput = true;    // Flag to check if new input starts

    public SimpleCalculator() {
        // Set frame properties
        setTitle("Simple Calculator");
        setSize(300, 400);
        setLayout(new BorderLayout());

        // --- Text field at the top ---
        textField = new TextField();
        textField.setEditable(false);
        add(textField, BorderLayout.NORTH);

        // --- Panel for buttons with GridLayout ---
        Panel buttonPanel = new Panel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5)); // 4x4 grid with gaps

        // --- Buttons for digits and operations ---
        String[] buttons = {
            "7", "8", "9", "+",
            "4", "5", "6", "-",
            "1", "2", "3", "*",
            "0", "C", "=", "%"
        };

        for (String label : buttons) {
            Button b = new Button(label);
            b.addActionListener(this);
            buttonPanel.add(b);
        }

        add(buttonPanel, BorderLayout.CENTER);

        // Close window event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (command.matches("[0-9]")) { // Digit pressed
            if (isNewInput) {
                textField.setText(command);
                isNewInput = false;
            } else {
                textField.setText(textField.getText() + command);
            }
        } 
        else if (command.equals("C")) { // Clear
            textField.setText("");
            num1 = 0;
            operator = "";
            isNewInput = true;
        } 
        else if (command.equals("=")) { // Compute result
            double num2 = Double.parseDouble(textField.getText());
            double result = 0;

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "%": 
                    if (num2 != 0) result = num1 % num2; 
                    else {
                        textField.setText("Error: /0");
                        isNewInput = true;
                        return;
                    }
                    break;
            }
            textField.setText(String.valueOf(result));
            operator = "";
            isNewInput = true;
        } 
        else { // Operator pressed (+, -, *, %)
            num1 = Double.parseDouble(textField.getText());
            operator = command;
            isNewInput = true;
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}
