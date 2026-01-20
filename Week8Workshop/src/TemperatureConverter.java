import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TemperatureConverter extends JFrame {
    JTextField celsius, fahrenheit;

    public TemperatureConverter() {
        setTitle("Celsius to Fahrenheit");
        setSize(250, 150);
        setLayout(new GridLayout(3, 2));

        celsius = new JTextField();
        fahrenheit = new JTextField();
        fahrenheit.setEditable(false);

        JButton convert = new JButton("Convert");

        add(new JLabel("Celsius"));
        add(celsius);
        add(new JLabel("Fahrenheit"));
        add(fahrenheit);
        add(convert);

        convert.addActionListener(e -> {
            double c = Double.parseDouble(celsius.getText());
            double f = (c * 9 / 5) + 32;
            fahrenheit.setText(String.valueOf(f));
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new TemperatureConverter();
    }
}
