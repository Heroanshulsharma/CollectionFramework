package com.map;

import java.util.Hashtable;

public class HashTableDemo {

    public static void main(String[] args) throws InterruptedException {
        Hashtable<Integer, String> map= new Hashtable<>();


        Thread thread1 = new Thread(()->{
                for (int i=1;i<1000;i++){
                    map.put(i, "Anshul");
                }
        });
        Thread thread2 = new Thread(()->{
            for (int i=1000;i<=2000;i++){
                map.put(i, "Sharma");
            }
        });
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(map.size());
    }
}
