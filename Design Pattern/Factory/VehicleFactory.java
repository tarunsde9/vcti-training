package FactoryDP;

import FactoryDP.Vehicle;

import FactoryDP.VehicleFactory;

public class VehicleFactory {
    Vehicle obj;
    public Vehicle getInstance(String type) {
        if(type.equals("bike")) {
            obj = new Bike();
        } else if(type.equals("car")) {
            obj = new Car();
        } else if(type.equals("truck")) {
            obj = new Truck();
        }
        return obj;
    }
}
