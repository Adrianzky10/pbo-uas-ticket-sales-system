package view;

import javax.swing.*;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import dao.UserDAO;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {

    private JLabel titleLabel;
    private JLabel usernameLabel;
    private JLabel passwordLabel;

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton loginButton;

    public LoginFrame() {
        initializeComponents();
        initializeFrame();
    }

    private void initializeComponents() {

        titleLabel = new JLabel("Sistem Informasi Penjualan Tiket", SwingConstants.CENTER);

        usernameLabel = new JLabel("Username");
        passwordLabel = new JLabel("Password");

        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        loginButton = new JButton("Login");

        loginButton.addActionListener(new ActionListener() {

        @Override
        public void actionPerformed(ActionEvent e) {
            login();
        }

});
    }

    private void initializeFrame() {

    setTitle("Login");

    setSize(400, 250);

    setLocationRelativeTo(null);

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    setLayout(new GridBagLayout());

    addComponents();

}
    private void addComponents() {

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.insets = new Insets(10, 10, 10, 10);

    gbc.fill = GridBagConstraints.HORIZONTAL;

    // Judul
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    add(titleLabel, gbc);

    // Username
    gbc.gridwidth = 1;

    gbc.gridx = 0;
    gbc.gridy = 1;
    add(usernameLabel, gbc);

    gbc.gridx = 1;
    add(usernameField, gbc);

    // Password
    gbc.gridx = 0;
    gbc.gridy = 2;
    add(passwordLabel, gbc);

    gbc.gridx = 1;
    add(passwordField, gbc);

    // Tombol Login
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 2;

    add(loginButton, gbc);

}
    private void login() {

    String username = usernameField.getText();

    String password = String.valueOf(passwordField.getPassword());

    UserDAO userDAO = new UserDAO();

    boolean success = userDAO.login(username, password);

    if (success) {

        JOptionPane.showMessageDialog(this, "Login berhasil");

        new MainFrame().setVisible(true);

        dispose();

    } else {

        JOptionPane.showMessageDialog(this, "Username atau Password salah");

    }

}
    
}