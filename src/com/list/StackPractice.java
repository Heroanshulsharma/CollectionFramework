package com.list;

import java.util.LinkedList;
import java.util.Stack;

public class StackPractice {

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<Integer>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack);
        stack.pop();
        System.out.println(stack);
        stack.peek();
        System.out.println(stack);

        // LinkedList Implementation as Stack
        LinkedList <Integer> list = new LinkedList<Integer>();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);

        System.out.println(list);

        list.removeLast();
        System.out.println(list);

        list.getLast();
        System.out.println(list);

    }




}
