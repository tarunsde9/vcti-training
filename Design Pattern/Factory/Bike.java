package FactoryDP;

import FactoryDP.Vehicle;

import FactoryDP.VehicleFactory;

public class Bike implements Vehicle {
    @Override
    public String getType() {
        return "This is a bike.";
    }
    public int getNoOfWheels() {
        return 2;
    }
    public int getCapacity() {
        return 2;
    }
}
