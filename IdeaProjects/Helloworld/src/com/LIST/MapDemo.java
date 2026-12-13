package com.LIST;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
//    key value pair

    public static void main(String[] args) {
        Map<Integer, String> usermap = new HashMap<>();
        usermap.put(1,"anuj");
        usermap.put(2, "kunal");
        usermap.put(3,"anish");

//        System.out.println("user with id 2 : " + usermap.get(1));

        System.out.println("all users :");

        for(Map.Entry<Integer,String> entry : usermap.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }

}
