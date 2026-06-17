package model;

public abstract class Vehicle {

    protected String vehicleId;
    protected String brand;

    public Vehicle(String vehicleId, String brand) {
        this.vehicleId = vehicleId;
        this.brand = brand;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public abstract void displayInfo();
}