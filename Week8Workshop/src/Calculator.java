import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame {
    JTextField n1, n2, result;

    public Calculator() {
        setTitle("Calculator");
        setSize(300, 200);
        setLayout(new GridLayout(4, 2));

        n1 = new JTextField();
        n2 = new JTextField();
        result = new JTextField();
        result.setEditable(false);

        JButton add = new JButton("+");
        JButton sub = new JButton("-");
        JButton mul = new JButton("*");
        JButton div = new JButton("/");

        add(new JLabel("Number 1"));
        add(n1);
        add(new JLabel("Number 2"));
        add(n2);

        add(add); add(sub); add(mul); add(div);
        add(new JLabel("Result"));
        add(result);

        ActionListener al = e -> {
            double a = Double.parseDouble(n1.getText());
            double b = Double.parseDouble(n2.getText());
            double r = 0;

            if (e.getSource() == add) r = a + b;
            if (e.getSource() == sub) r = a - b;
            if (e.getSource() == mul) r = a * b;
            if (e.getSource() == div) r = a / b;

            result.setText(String.valueOf(r));
        };

        add.addActionListener(al);
        sub.addActionListener(al);
        mul.addActionListener(al);
        div.addActionListener(al);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
