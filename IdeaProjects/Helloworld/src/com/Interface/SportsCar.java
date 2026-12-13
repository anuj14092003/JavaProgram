package com.Interface;

public class SportsCar implements  CarControls{

    @Override
    public void turnright() {
        System.out.println("sports right");
    }

    @Override
    public void turnleft() {
        System.out.println("sports left");

    }

    @Override
    public void applybrakes() {
        System.out.println("sports brake");

    }
}
