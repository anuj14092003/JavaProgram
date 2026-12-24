package com.oops;
class A{

    {
        System.out.println("non staic block of class A");
    }
    A(){
        System.out.println("A class constructor");
    }
    static {
        System.out.println(" staic block of class A");
    }

}
class B extends A{
    static {
        System.out.println(" staic block of class B");
    }
    B(){
        System.out.println("B class constructor");
    }
    {
        System.out.println("non staic block of class B");
    }


}
public class Blocks {
    public static void main(String[] args) {
//        new A();
        new B();

    }

}


