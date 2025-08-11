package com.map;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static java.util.Collections.*;

public class ImmutableMap {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1, 1);
        map.put(2, 2);
        map.put(3, 3);

        Map<Integer, Integer> map2 = unmodifiableMap(map);
//        map2.put(2,3);

        Map<Integer, Integer> integerIntegerMap = Map.of(1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10);
        System.out.println(integerIntegerMap);

        Map<Integer, Integer> bdaMap = Map.ofEntries(Map.entry(1, 1), Map.entry(5,5));
        System.out.println(bdaMap);
    }

}
