package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Top3FrequentWordIMpl {

    public static void main(String[] args) {
        String str = "Java is object orient programming language api, Java has stream api feature, Java stream support date and time api which has been introduce in java8";

        //group the data based on value and its count
        Map<String, Long> collect = Arrays.stream(
                str.toLowerCase()
                        .split(" ")
        ).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Collect data" + collect);

        // sorted out the data

        List<Map.Entry<String, Long>> sortedList = collect.entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed()).toList();

        System.out.println("Sorted data " + sortedList);
        List<Long> topFrequent = sortedList
                .stream()
                .map(x -> x.getValue())
                .distinct()
                .limit(2).toList();

        System.out.println("topFrequent" + topFrequent);

        List<Map.Entry<String, Long>> finalList = sortedList.stream()
                .filter(x -> topFrequent.contains(x.getValue())).toList();

        System.out.println(finalList);
    }
}
