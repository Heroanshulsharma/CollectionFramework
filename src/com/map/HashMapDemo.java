package com.map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo {

    public static void main(String[] args) {
        HashMap <Integer, String> map = new HashMap<>(10,0.5f);
        map.put(1,"Anshul");
        map.put(2, "Tejas");
        map.put(1,"Sourabh");
        map.put(null, "Anshul");
        map.put(null, "Ojas");
        System.out.println(map);

        System.out.println(map.get(32));

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("Priya"));

        Set<Integer> set = map.keySet();
        set.forEach(System.out::println);

        for (Map.Entry<Integer, String> set2 : map.entrySet()) {
            set2.setValue(set2.getValue().toUpperCase());
        }
        System.out.println(map);
        Student s1 = new Student("Anshul", 100);
        Student s2 = new Student("Tejas", 100);
        Student s3 = new Student("Anshul", 100);
        Student s4 = new Student("Anshul", 100);

        HashMap<Student, Integer> map2= new HashMap<>();
        map2.put(s1, 1);
        map2.put(s2,2);
        map2.put(s3,3);
        map2.put(s4,4);
        System.out.println(map2);
    }
}

class Student{
    String name;
    Integer marks;

    public Student(String name, Integer marks) {
        this.name = name;
        this.marks = marks;
    }

    public String name() {
        return name;
    }

    public Student setName(String name) {
        this.name = name;
        return this;
    }

    public Integer marks() {
        return marks;
    }

    public Student setMarks(Integer marks) {
        this.marks = marks;
        return this;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}