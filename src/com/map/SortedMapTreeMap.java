package com.map;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapTreeMap {
    public static void main(String[] args) {
        SortedMap<Integer, String> map = new TreeMap<>();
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
    }
}
