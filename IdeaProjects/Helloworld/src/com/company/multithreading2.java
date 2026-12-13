package com.company;
class myrunnable1 implements Runnable{
    public void run(){
        while(true)
        {
            System.out.println("i m runnable");
        }
    }
}
class myrunnable2 implements Runnable{
        public void run(){
        while(true){
            System.out.println("i m not runnable");
        }
        }
}
public class multithreading2 {
    public static void main(String[] args) {
        myrunnable1 b1 = new myrunnable1();
        Thread g1 = new Thread(b1);
        myrunnable2 b2 = new myrunnable2();
        Thread g2 = new Thread(b2);
        g1.start();
        g2.start();
    }
}
