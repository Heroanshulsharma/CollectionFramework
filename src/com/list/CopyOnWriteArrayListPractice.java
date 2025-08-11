package com.list;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListPractice {

    public static void main(String[] args) {

        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list);

        list.forEach(e->{
            list.add(4);
        });
        System.out.println(list);

        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        System.out.println(arrayList);

        // The issue of ArrayList -> ConcurrentModificationException will occur in this
//        arrayList.forEach(e->{
//            arrayList.add(4);
//        });
        System.out.println(arrayList);
    }
}
