package com.LIST;

import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
//        unordered

        Set<String> roles = new HashSet<>();
        roles.add("ADMIN");
        roles.add("USER");
        roles.add("MANAGER");

//        add no duplicates but also no error
        roles.add("USER");

        System.out.println("ROLES ARE : ");
        for(String role : roles){
            System.out.println(role);
        }

    }
}
