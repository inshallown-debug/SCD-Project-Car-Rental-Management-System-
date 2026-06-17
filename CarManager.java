package service;

import model.Car;

public class CarManager {

    public void addCar(Car car) {
        DataStore.cars.add(car);
    }

    public Car findCar(String id) {
        for (Car c : DataStore.cars) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public String getAllCars() {
        StringBuilder sb = new StringBuilder();
        for (Car c : DataStore.cars) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}