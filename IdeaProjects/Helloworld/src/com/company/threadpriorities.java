package com.company;



class mythr1 extends Thread{
    public mythr1(String name){
        super(name);
    }
    public void run(){
        int i=0;
        while(i<5){
            System.out.println("my thread is running"  +this.getName());
            i++;}

    }
}
public class threadpriorities {
    public static void main(String[] args) {
        mythr1 t1 = new mythr1("anuj1");
        mythr1 t2 = new mythr1("anuj2");
        mythr1 t3 = new mythr1("anuj3");
        mythr1 t4 = new mythr1("anuj4");
        mythr1 t5 = new mythr1("anuj5");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setPriority(Thread.MIN_PRIORITY);
        t4.setPriority(Thread.MAX_PRIORITY);
        t5.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

    }
}
