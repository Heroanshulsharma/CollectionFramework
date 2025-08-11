package com.queue;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class LinkedListQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(1);
        queue.offer(2);

        System.out.println(queue);
        queue.clear();
        System.out.println(queue);

//        queue.remove(); //-> throw exception as queue is empty
        queue.poll(); // -> no exception

        queue.peek(); // No exception
//        queue.element(); //->throw exception as queue is empty

        Queue<Integer> queue2 = new ArrayBlockingQueue<>(2);
        queue2.add(1);
        queue2.add(2);
//        queue2.add(3); // Throw exception as queue capacity is full
        queue2.offer(3); // No exception but element wont be enqued
        System.out.println(queue2);
        Queue<Integer> queue3 = new PriorityQueue<>();
    }


}
