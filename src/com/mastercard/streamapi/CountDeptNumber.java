package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.*;

public class CountDeptNumber {

    public static void main(String[] args) {

        List<Employee> empDeptList = StreamUtils.getEmpDeptList();

        List<String> list = empDeptList.stream()
                .collect(groupingBy(Employee::getDept, counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() >= 2)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println(list);
    }
}
