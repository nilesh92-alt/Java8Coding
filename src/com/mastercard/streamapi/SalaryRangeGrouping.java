package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

enum SalaryRange {
    LOW,
    MEDIUM,
    HIGH
}

public class SalaryRangeGrouping {
    public static void main(String[] args) {

        List<Employee> employeesList = StreamUtils.getEmpDeptList();

        Map<SalaryRange, List<Employee>> collect = employeesList
                .stream()
                .collect(Collectors.groupingBy(e -> getSalaryRange(e.getSalary())));

        System.out.println(collect);
    }

    private static SalaryRange getSalaryRange(int salary) {
        if (salary < 50000)
            return SalaryRange.LOW;
        if (salary < 100000)
            return SalaryRange.MEDIUM;
        else return SalaryRange.HIGH;
    }
}

