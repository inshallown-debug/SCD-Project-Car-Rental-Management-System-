package model;

public class Rental {

    private String rentalId;

    private Car car;

    private Customer customer;

    public Rental(String rentalId,
                  Car car,
                  Customer customer) {

        this.rentalId = rentalId;
        this.car = car;
        this.customer = customer;
    }

    public String getRentalId() {
        return rentalId;
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }
}