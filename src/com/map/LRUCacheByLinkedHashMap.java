package com.map;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheByLinkedHashMap<K,V> extends LinkedHashMap<K,V> {

    private int capacity;


    LRUCacheByLinkedHashMap(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size()>capacity;
    }

    public static void main(String[] args) {
        LRUCacheByLinkedHashMap<String, Integer> cache = new LRUCacheByLinkedHashMap<>(3);
        cache.put("Anshul",1);
        cache.put("Bindal", 2);
        cache.put("Tejas", 3);
        System.out.println(cache);
        cache.put("Priya", 4);
        System.out.println(cache);
        cache.put("Bindal", 5);
        System.out.println(cache);
        cache.put("Sourabh", 6);
        System.out.println(cache);

        // Latest used will be at top
        // Least recently Used (LRU) Cache will be deleted
    }

}
