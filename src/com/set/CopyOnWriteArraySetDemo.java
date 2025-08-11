package com.set;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArraySetDemo {
    public static void main(String[] args) {
        CopyOnWriteArraySet<Integer> set = new CopyOnWriteArraySet<>();
        ConcurrentSkipListSet<Integer> set2 = new ConcurrentSkipListSet<>();

        for (int i=1;i<=5;i++){
set.add(i);
set2.add(i);

        }

        for(Integer num: set){
            System.out.println(num);
            set.add(6);
        }
        // 6 not coming on output bcuz it is added in anohter copy
        System.out.println(set);
        for(Integer num: set2){
            System.out.println(num);
            set2.add(6);
        }
        // 6 in output bcuz this is weakly consistent
        System.out.println(set2);
    }
}
