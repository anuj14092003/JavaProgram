package com.Interface;

public class ElectricCar implements CarControls {

    @Override
    public void turnright() {
        System.out.println("electric right");
    }

    @Override
    public void turnleft() {
        System.out.println("electric left");

    }

    @Override
    public void applybrakes() {
        System.out.println("electric brake");
    }
}
