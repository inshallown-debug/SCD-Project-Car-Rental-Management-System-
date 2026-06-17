package model;

public class Car extends Vehicle {

    private String model;
    private double rentPerDay;
    private boolean available;

    public Car(String vehicleId, String brand,
               String model,double rentPerDay) {

        super(vehicleId, brand);

        this.model = model;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public String getModel() {
        return model;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public void displayInfo() {

        System.out.println(
                vehicleId + " "
                + brand + " "
                + model);
    }
}