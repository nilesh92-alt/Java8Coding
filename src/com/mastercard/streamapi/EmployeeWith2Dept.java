package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeWith2Dept {
    public static void main(String[] args) {

        List<Employee> empWithMultipleDept = StreamUtils.getEmpWithMultipleDept();

        Map<String, List<Employee>> collect = empWithMultipleDept
                .stream()
                .collect(Collectors.groupingBy(Employee::getName));

        System.out.println(collect);

        List<String> stringStream = collect
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() > 1)
                .peek(x-> System.out.println(x))
                .map(Map.Entry::getKey).toList();
        System.out.println(stringStream);
    }
}
