package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostCommonFirstLetter {
    public static void main(String[] args) {

        List<Employee> empDeptList = StreamUtils.getEmpDeptList();

        Map.Entry<Character, Long> characterLongEntry = empDeptList.stream()
                .map(e -> e.getName().charAt(0))
                .collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting()
                )).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);


        System.out.println(characterLongEntry);

    }
}
