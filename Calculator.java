import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JButton add, sub, mul, div, clear;

    Calculator() {
        setTitle("Simple Calculator");

        // Text fields
        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t3 = new JTextField(10);
        t3.setEditable(false);

        // Buttons
        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");
        clear = new JButton("Clear");

        // Layout
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("First Number"));
        add(t1);
        add(new JLabel("Second Number"));
        add(t2);
        add(new JLabel("Result"));
        add(t3);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(clear);

        // Action listeners
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);

        // Frame settings
        setSize(300, 300);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == clear) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return;
            }

            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());

            if (e.getSource() == add) {
                t3.setText(String.valueOf(a + b));
            } else if (e.getSource() == sub) {
                t3.setText(String.valueOf(a - b));
            } else if (e.getSource() == mul) {
                t3.setText(String.valueOf(a * b));
            } else if (e.getSource() == div) {
                if (b == 0) {
                    JOptionPane.showMessageDialog(this, "Cannot divide by zero");
                } else {
                    t3.setText(String.valueOf(a / b));
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
