package com.map;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapPractice {
    public static void main(String[] args) {
        Map<Days, String> map = new EnumMap<>(Days.class);
        map.put(Days.THURSDAY, "Sleep");
        map.put(Days.TUESDAY, "Or sona he");
        System.out.println(map);
    }

}

enum  Days{
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}