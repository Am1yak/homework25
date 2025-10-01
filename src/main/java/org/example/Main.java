package org.example;

public class Main {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        TruckFactory truckFactory = new TruckFactory();

        Client carClient = new Client(carFactory);
        carClient.run();

        Client truckClient = new Client(truckFactory);
        truckClient.run();
    }
}