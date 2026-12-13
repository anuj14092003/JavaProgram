package com.multithreading;

public class count extends Thread{
    private counter COUNTER;
    public count (counter COUNTER){
        this.COUNTER = COUNTER;

    }
    @Override
    public void run(){
        for(int i = 0;i<1000;i++){
            COUNTER.increment();
        }
    }
}
