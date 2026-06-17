package gui;

import model.Customer;
import service.CustomerManager;

import javax.swing.*;

public class CustomerFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JTextField id, name, phone;
    JTextArea area;

    CustomerManager cm = new CustomerManager();

    public CustomerFrame() {

        setTitle("Customer Module");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        id = new JTextField();
        name = new JTextField();
        phone = new JTextField();

        id.setBounds(120, 20, 150, 25);
        name.setBounds(120, 60, 150, 25);
        phone.setBounds(120, 100, 150, 25);

        add(new JLabel("ID:")).setBounds(20, 20, 100, 25);
        add(new JLabel("Name:")).setBounds(20, 60, 100, 25);
        add(new JLabel("Phone:")).setBounds(20, 100, 100, 25);

        add(id);
        add(name);
        add(phone);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(300, 40, 120, 30);
        add(addBtn);

        JButton viewBtn = new JButton("View");
        viewBtn.setBounds(300, 90, 120, 30);
        add(viewBtn);

        area = new JTextArea();
        JScrollPane sp = new JScrollPane(area);
        sp.setBounds(20, 200, 440, 150);
        add(sp);

        addBtn.addActionListener(e -> {
            Customer c = new Customer(
                    id.getText(),
                    name.getText(),
                    phone.getText()
            );

            cm.addCustomer(c);
            JOptionPane.showMessageDialog(null, "Customer Added");
        });

        viewBtn.addActionListener(e -> {
            area.setText(cm.getAllCustomers());
        });

        setVisible(true);
    }
}