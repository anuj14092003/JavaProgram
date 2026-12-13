package com.multithreading;

public class test {
    public static void main(String[] args) {
        counter COUNTER  = new counter();
        count t1 = new count(COUNTER);
        count t2 = new count(COUNTER);
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        }catch(Exception e){

        }
        System.out.println(COUNTER.getCount());
    }
}
;
