package com.mastercard.functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private int salary;


    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


}

public class FunctionImpl {

    public static void main(String[] args) {

        List<Employee> listEmp = Arrays.asList(new Employee(1, "Nilesh", 2000),
                new Employee(2, "Vibha", 6000),
                new Employee(3, "Advay", 5000),
                new Employee(4, "Anuja", 8000),
                new Employee(5, "Nikhil", 4000));

        Function<List<Employee>, List<Employee>> highSalaryEmp = (empList) -> {
            return empList
                    .stream()
                    .filter(e -> e.getSalary() > 6000)
                    .collect(Collectors.toList());
        };

        System.out.println("Final result is " + highSalaryEmp.apply(listEmp));


    }
}
