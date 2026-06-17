package service;

import model.Car;
import model.Customer;
import model.Rental;

public class RentalManager {

    CarManager carManager = new CarManager();
    CustomerManager customerManager = new CustomerManager();

    public String rentCar(String rentalId, String carId, String customerId) {

        Car car = carManager.findCar(carId);
        Customer customer = customerManager.findCustomer(customerId);

        if (car == null) return "Car not found";
        if (customer == null) return "Customer not found";

        if (!car.isAvailable()) {
            return "Car already rented";
        }

        car.setAvailable(false);

        Rental rental = new Rental(rentalId, car, customer);
        DataStore.rentals.add(rental);

        return "Car rented successfully";
    }

    public String returnCar(String carId) {

        for (Rental r : DataStore.rentals) {
            if (r.getCar().getId().equals(carId)) {
                r.getCar().setAvailable(true);
                return "Car returned successfully";
            }
        }

        return "Rental not found";
    }

    public String getAllRentals() {

        StringBuilder sb = new StringBuilder();

        for (Rental r : DataStore.rentals) {
            sb.append(r.toString()).append("\n");
        }

        return sb.toString();
    }
}