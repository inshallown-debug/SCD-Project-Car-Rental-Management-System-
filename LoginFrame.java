package gui;

import service.LoginManager;

import javax.swing.*;

public class LoginFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {

        setTitle("Login");
        setSize(350, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel uLabel = new JLabel("Username:");
        uLabel.setBounds(30, 30, 100, 25);
        add(uLabel);

        usernameField = new JTextField();
        usernameField.setBounds(120, 30, 150, 25);
        add(usernameField);

        JLabel pLabel = new JLabel("Password:");
        pLabel.setBounds(30, 70, 100, 25);
        add(pLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(120, 70, 150, 25);
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(120, 110, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> {

            LoginManager lm = new LoginManager();

            if (lm.login(usernameField.getText(),
                    new String(passwordField.getPassword()))) {

                JOptionPane.showMessageDialog(null, "Login Success");

                dispose();
                new DashboardFrame();

            } else {
                JOptionPane.showMessageDialog(null, "Invalid Login");
            }
        });

        setVisible(true);
    }
}