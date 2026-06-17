package gui;

import javax.swing.*;

public class DashboardFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DashboardFrame() {

        setTitle("Dashboard");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton carBtn = new JButton("Manage Cars");
        carBtn.setBounds(100, 40, 180, 30);
        add(carBtn);

        JButton custBtn = new JButton("Manage Customers");
        custBtn.setBounds(100, 90, 180, 30);
        add(custBtn);

        JButton rentBtn = new JButton("Rental System");
        rentBtn.setBounds(100, 140, 180, 30);
        add(rentBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(100, 190, 180, 30);
        add(logoutBtn);

        // ✔ FIXED NAVIGATION
        carBtn.addActionListener(e -> new CarFrame());
        custBtn.addActionListener(e -> new CustomerFrame());
        rentBtn.addActionListener(e -> new RentalFrame());

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}