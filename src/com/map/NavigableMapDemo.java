package com.map;

import java.util.NavigableMap;
import java.util.SortedMap;
import java.util.TreeMap;

public class NavigableMapDemo {
    public static void main(String[] args) {
        NavigableMap<Integer, String> map = new TreeMap<>();
        map.put(5, "Anshul");
        map.put(2, "Shubham");
        map.put(3, "Priya");
        map.put(1, "Tejas");
        map.put(4, "Palak");
        System.out.println(map);
        System.out.println(map.headMap(3));
        System.out.println(map.subMap(2,4));
        System.out.println(map.reversed());
        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
        System.out.println(map.lastEntry());

        //Special methods of this interface

        System.out.println(map.ceilingKey(3));
        System.out.println(map.descendingKeySet());
        System.out.println(map.firstEntry());
        System.out.println(map.higherEntry(3));
        System.out.println(map.lowerEntry(5));
    }
}
