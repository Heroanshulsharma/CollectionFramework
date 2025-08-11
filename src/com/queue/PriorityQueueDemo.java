package com.queue;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue <Integer> queue = new PriorityQueue<>();
        queue.add(5);
        queue.add(3);
        queue.add(87);
        queue.add(45);

        System.out.println(queue);
        while (!queue.isEmpty()){
            System.out.println(queue.poll());
        }
        PriorityQueue <Integer> queue2 = new PriorityQueue<>(Comparator.reverseOrder());
        queue2.add(5);
        queue2.add(3);
        queue2.add(87);
        queue2.add(45);

        System.out.println(queue2);
        while (!queue2.isEmpty()){
            System.out.println(queue2.poll());
        }
    }
}
