import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegistrationForm extends JFrame {
    JTextField name, email, username;
    JPasswordField password;
    JButton register;

    public RegistrationForm() {
        setTitle("User Registration");
        setSize(300, 300);
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Name:"));
        name = new JTextField();
        add(name);

        add(new JLabel("Email:"));
        email = new JTextField();
        add(email);

        add(new JLabel("Username:"));
        username = new JTextField();
        add(username);

        add(new JLabel("Password:"));
        password = new JPasswordField();
        add(password);

        register = new JButton("Register");
        add(register);

        register.addActionListener(e -> registerUser());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void registerUser() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/workshopdb", "root", "");

            String sql = "INSERT INTO users(name,email,username,password) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name.getText());
            ps.setString(2, email.getText());
            ps.setString(3, username.getText());
            ps.setString(4, new String(password.getPassword()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registration Successful");

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
