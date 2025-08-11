package com.queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeDemo {
    public static void main(String[] args) {
        Deque<Integer> queue= new ArrayDeque<>();
        queue.addFirst(5);
        queue.addLast(10);
        queue.offerFirst(1);
        queue.offerLast(15);
        System.out.println(queue);

        System.out.println(queue.removeFirst());
        System.out.println(queue.pollLast());
        System.out.println(queue);
    }
}
