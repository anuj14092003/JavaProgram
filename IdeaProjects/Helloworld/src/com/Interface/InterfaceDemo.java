package com.Interface;

public class InterfaceDemo {
    public static void main(String[] args) {
//
//        ElectricCar e1 = new ElectricCar();
//        e1.applybrakes();
//        e1.turnleft();
//        e1.turnleft();

        CarControls mycar =  new ElectricCar();
        mycar.turnleft();
        CarControls mycar2 = new SportsCar();
        mycar2.turnright();

    }
}
