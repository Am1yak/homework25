package org.example;

public class Client {
    private Transport transport;

    public Client(TransportFactory transportFactory) {
        transport = transportFactory.createTransport();
    }

    public void run() {
        transport.move();
    }
}
