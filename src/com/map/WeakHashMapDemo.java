package com.map;

import java.util.WeakHashMap;

public class WeakHashMapDemo {

    public static void main(String[] args) throws InterruptedException {
        WeakHashMap<String, String> map = new WeakHashMap<>();

        map.put(new String("abc"), "def");
        map.put(new String("ghi"), "jkl");

        System.out.println(map);
        Thread.sleep(10000);
        System.gc();
        System.out.println(map);
    }
}
