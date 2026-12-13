package com.encap;



class Car {
   private String brand;
     private String color;
   private int speed;

    public Car(String brand, String color,int speed) {
        System.out.println("constructor called");
        this.brand = brand;
        this.color = color;
        this.speed = speed;

    }

    public void drive(){
        System.out.println(brand + " is driving at speed of" + speed);
    }

    public void setSpeed(int speed) {
        if(speed<0){
            speed=0;
        }
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    } }
    public class EncapDemo {
        public static void main(String[] args) {
            Car car1 = new Car("KIA","RED" ,100);
            car1.setSpeed(-200);
//            car1.speed = 100;
//            car1.brand ="Swift";
//            car1.color = "White";
            car1.drive();





    }
}

