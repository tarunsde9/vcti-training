package FactoryDP;

import FactoryDP.Vehicle;

import FactoryDP.VehicleFactory;

public class Car implements Vehicle {
    @Override
    public String getType() {
        return "This is a car.";
    }

    @Override
    public int getNoOfWheels() {
        return 4;
    }

    @Override
    public int getCapacity() {
        return 5;
    }
}
