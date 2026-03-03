package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.*;

public class DeptAverageSalary {
    public static void main(String[] args) {

        List<Employee> employeeList = StreamUtils.getEmpDeptList();

        Map<String, Double> collect = employeeList.stream()
                .collect(groupingBy(Employee::getDept, averagingInt(Employee::getSalary)));

        System.out.println(collect);

    }
}
