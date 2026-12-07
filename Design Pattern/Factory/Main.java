package FactoryDP;

import FactoryDP.Vehicle;

import FactoryDP.VehicleFactory;

public class Main {
    public static void main(String[] args) {
        VehicleFactory v = new VehicleFactory();

        Vehicle instance = v.getInstance("car");
        Vehicle instance2 = v.getInstance("bike");

        System.out.println(instance.getType());

        System.out.println(instance2.getNoOfWheels());

    }
}
