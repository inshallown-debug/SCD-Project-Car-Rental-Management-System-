package gui;

import service.RentalManager;

import javax.swing.*;

public class RentalFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JTextField rentalId, carId, customerId;
    JTextArea area;

    RentalManager rm = new RentalManager();

    public RentalFrame() {

        setTitle("Rental Module");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        rentalId = new JTextField();
        carId = new JTextField();
        customerId = new JTextField();

        rentalId.setBounds(120, 20, 150, 25);
        carId.setBounds(120, 60, 150, 25);
        customerId.setBounds(120, 100, 150, 25);

        add(new JLabel("Rental ID:")).setBounds(20, 20, 100, 25);
        add(new JLabel("Car ID:")).setBounds(20, 60, 100, 25);
        add(new JLabel("Customer ID:")).setBounds(20, 100, 100, 25);

        add(rentalId);
        add(carId);
        add(customerId);

        JButton rentBtn = new JButton("Rent");
        rentBtn.setBounds(300, 40, 120, 30);
        add(rentBtn);

        JButton returnBtn = new JButton("Return");
        returnBtn.setBounds(300, 80, 120, 30);
        add(returnBtn);

        JButton viewBtn = new JButton("View");
        viewBtn.setBounds(300, 120, 120, 30);
        add(viewBtn);

        area = new JTextArea();
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(20, 200, 440, 150);
        add(sp);

        rentBtn.addActionListener(e -> {
            String msg = rm.rentCar(
                    rentalId.getText(),
                    carId.getText(),
                    customerId.getText()
            );

            JOptionPane.showMessageDialog(null, msg);
        });

        returnBtn.addActionListener(e -> {
            String msg = rm.returnCar(carId.getText());
            JOptionPane.showMessageDialog(null, msg);
        });

        viewBtn.addActionListener(e -> {
            area.setText(rm.getAllRentals());
        });

        setVisible(true);
    }
}