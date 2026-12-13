package com.FunctionaLInterface;

// only one abstract method

@FunctionalInterface
interface Bookaction {
    void perform();

}
interface Operation {
    int add(int a , int  b);
}

public class FunctionalLInterfaceDemo {
    public static void main(String[] args) {
//        step1

//Bookaction action = new Bookaction() {
//    @Override
//    public void perform() {
//        System.out.println("action performed");
//    }
//};

//        step 2

//        Bookaction action = () ->{
//            System.out.println("action performed");
//        };

//         step 3

//        Bookaction action =() -> System.out.println("action performed");
//
//action.perform();

//        interface with parameters

            Operation sum = (int a , int b) ->{ return a+b ;};
        System.out.println( sum.add(2,5));

//        Thread interface

        new Thread(()-> System.out.println("New thread created")).start();


    }
}
