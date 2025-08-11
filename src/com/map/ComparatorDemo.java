package com.map;

import java.util.ArrayList;
import java.util.List;

public class ComparatorDemo {

    public static void main(String[] args) {

        Employee e1 = new Employee("Anshul", 1);
        Employee e2 = new Employee("Shubham", 5);
        Employee e3 = new Employee("Priya", 3);
        Employee e4 = new Employee("Tejas", 2);

        List<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);
        employees.add(e4);

        System.out.println(employees);
        System.out.println("List after sorting");
        employees.sort(null);
        System.out.println(employees);


    }
}
class  Employee implements  Comparable<Employee>{


    private String name;
    private int empId;

    public Employee(String name, int empId) {
        this.name = name;
        this.empId = empId;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", empId=" + empId +
                '}';
    }

    public String name() {
        return name;
    }

    public Employee setName(String name) {
        this.name = name;
        return this;
    }

    public int empId() {
        return empId;
    }

    public Employee setEmpId(int empId) {
        this.empId = empId;
        return this;
    }
    @Override
    public int compareTo(Employee o) {
        return o.empId()-this.empId();
    }
}