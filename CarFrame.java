package gui;

import model.Car;
import service.CarManager;

import javax.swing.*;

public class CarFrame extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JTextField id, brand, model, rent;
    JTextArea area;

    CarManager cm = new CarManager();

    public CarFrame() {

        setTitle("Car Module");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        id = new JTextField();
        brand = new JTextField();
        model = new JTextField();
        rent = new JTextField();

        id.setBounds(120, 20, 150, 25);
        brand.setBounds(120, 60, 150, 25);
        model.setBounds(120, 100, 150, 25);
        rent.setBounds(120, 140, 150, 25);

        add(new JLabel("ID:")).setBounds(20, 20, 100, 25);
        add(new JLabel("Brand:")).setBounds(20, 60, 100, 25);
        add(new JLabel("Model:")).setBounds(20, 100, 100, 25);
        add(new JLabel("Rent:")).setBounds(20, 140, 100, 25);

        add(id);
        add(brand);
        add(model);
        add(rent);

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
            Car c = new Car(
                    id.getText(),
                    brand.getText(),
                    model.getText(),
                    Double.parseDouble(rent.getText())
            );

            cm.addCar(c);
            JOptionPane.showMessageDialog(null, "Car Added");
        });

        viewBtn.addActionListener(e -> {
            area.setText(cm.getAllCars());
        });

        setVisible(true);
    }
}