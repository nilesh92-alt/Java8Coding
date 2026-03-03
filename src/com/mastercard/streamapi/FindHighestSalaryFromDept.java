package com.mastercard.streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindHighestSalaryFromDept {
    public static void main(String[] args) {

        List<Employee> employeeList = StreamUtils.getEmpDeptList();

        Map<String, Optional<Employee>> collect = employeeList.stream().
                collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        System.out.println(collect);
    }
}
