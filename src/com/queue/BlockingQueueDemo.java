package com.queue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

class Producer implements Runnable{

    private  Integer value =0;
    private BlockingQueue<Integer> queue;

    public Producer(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {

        while(true){
    try {
        System.out.println("Producer Producing" +value);
            queue.put(value++);
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }}
}
     class  Consumer implements Runnable{
    private BlockingQueue<Integer> queue;

         public Consumer(BlockingQueue<Integer> queue) {
             this.queue = queue;
         }

         @Override
         public void run() {
             while (true) {
                 try {
                     System.out.println("Consumer consuming " + queue.take());
                 } catch (InterruptedException e) {
                     throw new RuntimeException(e);
                 }

             }         }
     }

public class BlockingQueueDemo {


    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
    Thread t1 = new Thread(new Producer(queue));
    Thread t2= new Thread(new Consumer(queue));
    t1.start();
    t2.start();


        }
    }
