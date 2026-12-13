package com.multithreading;



// JOIN, SETPRIORITY, YEILD, DAEMON THREAD(setDaemon),START,RUN SLEEP,INTERRUPT

public class methods extends Thread{
//
//    public methods(String name ){
//        super(name);
//
//    }
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " -Priority: " + Thread.currentThread().getPriority() + " -count " + i);
            try {
                Thread.sleep(100);
            } catch (Exception e) {

            }


        }
    }
    public static void main(String[] args) throws InterruptedException {
//methods t1  = new methods("ANUJ");
//t1.setPriority(Thread.MIN_PRIORITY);
//t1.start();

        methods METHODS  = new methods();
        METHODS.setDaemon(true);
        METHODS.start();
        System.out.println("main done");

    }
}
// JOIN, SETPRIORITY, YEILD, DAEMON THREAD(setDaemon),START,RUN SLEEP,INTERRUPT
// daemon threads are background thread