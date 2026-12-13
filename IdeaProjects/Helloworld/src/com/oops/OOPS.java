package com.oops;

public class OOPS {
    public static void main(String[] args) {
        Car car1 = new Car();
//     car1.speed = 100;
//     car1.brand ="Swift";
//     car1.color = "White";
        car1.drive();

        Car car2 = new Car();
     car2.speed = 200;
//     car2.brand = "kia";
//     car2.color = "black";
        car2.drive();
        System.out.println(car2.getSpeed());
        car2.setSpeed(500);
        System.out.println(car2.getSpeed());

    }
}
