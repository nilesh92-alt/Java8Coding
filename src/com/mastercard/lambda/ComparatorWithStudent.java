package com.mastercard.lambda;


import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student {
    private int id;
    private String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Student id is " + this.id
                + " and student name is " + this.name;
    }
}

public class ComparatorWithStudent {
    public static void main(String[] args) {

        List<Student> studentList = Arrays.asList(new Student(10, "Nilesh"),
                new Student(20, "Advay"),
                new Student(11, "Vibha"),
                new Student(19, "Anuja"),
                new Student(50, "Nikhil"),
                new Student(51, "Nikhil"));

        // only if you compare single parameter
//        Collections.sort(studentList,
//                (a, b) ->
//                        b.getName().compareTo(a.getName()));

        studentList.sort(Comparator.comparing(Student::getName).reversed().thenComparing(Student::getId, Comparator.reverseOrder()));

        System.out.println("Student final list " + studentList);
    }
}
