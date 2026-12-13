package com.multithreading;

public class basics {
    public static void main(String[] args) {
        world World  = new world();
        Thread t1  = new Thread(World);
        t1.start();

        for(int i =0;i<10000;i++) {
            System.out.println("hello");
        }
    }
}
