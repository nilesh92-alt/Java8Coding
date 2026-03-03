package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class MapVsFlatMapImpl {

    public static void main(String[] args) {

        List<Employee> employees = StreamUtils.employeeList();

        //find out salary

        System.out.println("Emp salary " + employees
                .stream()
                .map(Employee::getSalary).toList());


        //get phoneNumber

        List<List<Integer>> phoneNumberList = employees
                .stream()
                .map(Employee::getPhoneNumber).toList();

        System.out.println("Phone Number with map " + phoneNumberList);


        List<Integer> phoneNumberUsingFlatMapList = employees
                .stream()
                .flatMap(emp -> emp.getPhoneNumber().stream()).toList();

        System.out.println("Phone number with flat " +
                "map " + phoneNumberUsingFlatMapList);

        List<List<Integer>> listOfInteger = Arrays.asList(
                Arrays.asList(55, 66, 7, 5, 9), Arrays.asList(12, 56, 99, 77, 57));

        System.out.println(listOfInteger.stream().flatMap(List::stream).collect(toList()));
    }
}
