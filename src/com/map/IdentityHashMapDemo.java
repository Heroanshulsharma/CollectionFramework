package com.map;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashMapDemo {
    public static void main(String[] args) {
        Map<String , String > map = new HashMap<>();
        map.put(new String ("Anshul"), "Bindal");
        map.put(new String ("Anshul"), "Tejas");
        System.out.println(map);

        Map<String , String > identityMap = new IdentityHashMap<>();
        identityMap.put(new String ("Anshul"), "Bindal");
        identityMap.put(new String ("Anshul"), "Tejas");
        System.out.println(identityMap);

    }
}
