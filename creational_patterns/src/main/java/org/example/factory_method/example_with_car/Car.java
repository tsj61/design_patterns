package org.example.factory_method.example_with_car;

public class Car implements MotorVehicle{

    @Override
    public void build() {
        System.out.println("Build Car");
    }
}
