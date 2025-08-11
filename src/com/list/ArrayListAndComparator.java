package com.list;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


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
        return "com.list.Student{" +
                "name='" + name + '\'' +
                ", marks=" + marks +
                '}';
    }
}

public class ArrayListAndComparator {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(5);
        list.add(1);
        list.add(3);
        System.out.println(list);

        list.sort(null);
        System.out.println(list);

        list.sort((a,b)->b-a);

        System.out.println(list);

        List<Student> students = new ArrayList<>();
        students.add(new Student("Zen", 20));
        students.add(new Student("Shubham", 15));
        students.add(new Student("Tejas", 20));

        students.sort((a,b)->b.marks-a.marks);
        System.out.println(students);

        Comparator<Student> comparator = Comparator.comparing(Student::marks).reversed().thenComparing(Student::name);
    students.sort(comparator);
        System.out.println(students);
    }

}
