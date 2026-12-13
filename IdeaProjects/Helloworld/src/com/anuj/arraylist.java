package com.anuj;

import java.util.ArrayList;
import java.util.List;

public class arraylist {
    public static void main(String[] args) {
//        ArrayList<Integer> list=new ArrayList<>(3);
//        list.add(2);
//        list.add(4);
//        list.add(5);
//        list.add(67);
//        list.add(278);
//        list.add(24);
//        System.out.println(list);
//        System.out.println(list.contains(41));
//        list.set(3,25);
//        System.out.println(list);
        class car{
            String brand;
            car(String brand){
                this.brand = brand;
            }
        }

        List<String> users =  new ArrayList<>();
        users.add("anuj");
        users.add("kunal");
        users.add("anish");


        System.out.println("all users");

//        iteration

        for(String user : users){
            System.out.println(user);
        }

        car car1 = new car("kia");
        car car2 = new car("ford");
         List<car> carList =  new ArrayList<>();
         carList.add(car1);
         carList.add(car2);

        System.out.println("all cars");
        for(car CAR : carList){
            System.out.println(CAR.brand);
        }

    }

}
