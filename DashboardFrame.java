package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Car Rental Management System");
        title.setBounds(130, 20, 250, 30);
        add(title);

        JButton carButton = new JButton("Manage Cars");
        carButton.setBounds(150, 80, 180, 40);
        add(carButton);

        JButton customerButton = new JButton("Manage Customers");
        customerButton.setBounds(150, 140, 180, 40);
        add(customerButton);

        JButton rentalButton = new JButton("Rental Management");
        rentalButton.setBounds(150, 200, 180, 40);
        add(rentalButton);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(150, 260, 180, 40);
        add(logoutButton);

        carButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(null,
                        "Car Management Module Coming Soon");
            }
        });

        customerButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(null,
                        "Customer Management Module Coming Soon");
            }
        });

        rentalButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                JOptionPane.showMessageDialog(null,
                        "Rental Management Module Coming Soon");
            }
        });

        logoutButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                dispose();

                new LoginFrame();
            }
        });

        setVisible(true);
    }
}