import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class FetchUserByName extends JFrame {
    JTextField name;
    JButton fetch;

    public FetchUserByName() {
        setTitle("Fetch User");
        setSize(250, 150);
        setLayout(new GridLayout(2, 2));

        name = new JTextField();
        fetch = new JButton("Fetch");

        add(new JLabel("Enter Name"));
        add(name);
        add(fetch);

        fetch.addActionListener(e -> fetchUser());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void fetchUser() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/workshopdb", "root", "");

            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM users WHERE name=?");
            ps.setString(1, name.getText());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this,
                    "Username: " + rs.getString("username") +
                    "\nEmail: " + rs.getString("email"));
            } else {
                JOptionPane.showMessageDialog(this, "User not found");
            }

            con.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FetchUserByName();
    }
}
