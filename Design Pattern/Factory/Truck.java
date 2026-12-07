package FactoryDP;

import FactoryDP.Vehicle;

import FactoryDP.VehicleFactory;

public class Truck implements Vehicle {
    @Override
    public String getType() {
        return "This is a truck.";
    }

    @Override
    public int getNoOfWheels() {
        return 6;
    }

    @Override
    public int getCapacity() {
        return 3;
    }
}
