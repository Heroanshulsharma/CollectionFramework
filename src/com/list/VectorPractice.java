package com.list;

import java.util.Vector;

public class VectorPractice {

    public static void main(String[] args) {

        Vector<Integer> vector = new Vector<>(5,2);
        vector.add(2);
        vector.add(2);
        vector.add(2);
        vector.add(2);
        vector.add(2);
        System.out.println(vector.capacity());
        vector.add(2);
        System.out.println(vector.capacity());
        vector.add(2);
        System.out.println(vector.capacity());
        vector.add(2);
        System.out.println(vector.capacity());
        vector.add(2);
        System.out.println(vector.capacity());
        vector.add(2);
        System.out.println(vector.capacity());

        vector.clear();

        Thread t1 = new Thread(()->{
            for (int i =0 ; i<1000; i++) vector.add(i);
        });

        Thread t2   = new Thread(()->{
            for (int i =0 ; i<1000; i++) vector.add(i);
        });

        t1.start();
        t2.start();

        t1.run();
        t2.run();
        System.out.println(vector.size());

    }



}
