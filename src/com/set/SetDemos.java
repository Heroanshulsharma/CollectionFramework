package com.set;

import com.sun.source.tree.Tree;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemos {
    public static void main(String[] args) {

        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(54);
        set.add(12);
        set.add(12);
        System.out.println(set);

        Set<Integer> set2 = new LinkedHashSet<>();
        set2.add(1);
        set2.add(54);
        set2.add(12);
        set2.add(12);
        System.out.println(set2);

        Set<Integer> set3 = new TreeSet<>();
        set3.add(1);
        set3.add(54);
        set3.add(12);
        set3.add(12);
        System.out.println(set3);


        // Same like map goes for EnumSet
    }
}
