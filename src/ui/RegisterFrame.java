package ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class RegisterFrame extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;

    public RegisterFrame() {
        setTitle("Register");
        setSize(350, 200);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Username:"));
        txtUser = new JTextField();
        add(txtUser);

        add(new JLabel("Password:"));
        txtPass = new JPasswordField();
        add(txtPass);

        JButton registerBtn = new JButton("Register");
        add(registerBtn);

        registerBtn.addActionListener(e -> registerUser());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    void registerUser() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword()).trim();
        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password");
            return;
        }
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("INSERT INTO users (username,password) VALUES (?,?)");
            pst.setString(1,u);
            pst.setString(2,p);
            pst.executeUpdate();
            pst.close();
            JOptionPane.showMessageDialog(this, "Registered. Please login.");
            new LoginFrame().setVisible(true);
            dispose();
        } catch (SQLIntegrityConstraintViolationException dup) {
            JOptionPane.showMessageDialog(this, "Username already exists.");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error registering user.");
        }
    }
}
