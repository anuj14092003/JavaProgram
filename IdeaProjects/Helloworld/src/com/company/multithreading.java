package com.company;

class mythread1 extends Thread{
      public void run(){
          int i=0;
          while(i<4){
              System.out.println("my thread is running");
          i++;}

      }
}
class mythread2 extends Thread{
    public void run(){
        int i=0;
        while(i<4){
            System.out.println("thread2 is not running");

        i++;}

    }
}

public class multithreading {
    public static void main(String[] args) {
        mythread1 t1 = new mythread1();
        mythread2 t2 = new mythread2();
        t1.start();
        t2.start();
    }
}
