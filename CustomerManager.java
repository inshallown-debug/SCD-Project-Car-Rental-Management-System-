package service;

import model.Customer;

public class CustomerManager {

    public void addCustomer(Customer c) {
        DataStore.customers.add(c);
    }

    public Customer findCustomer(String id) {
        for (Customer c : DataStore.customers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public String getAllCustomers() {
        StringBuilder sb = new StringBuilder();
        for (Customer c : DataStore.customers) {
            sb.append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}