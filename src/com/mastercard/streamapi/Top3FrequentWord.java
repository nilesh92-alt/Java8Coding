package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Top3FrequentWord {

    public static void main(String[] args) {
        String str = "Java is object orient programming language api, Java has stream api feature, Java stream support date and time api which has been introduce in java8";

        Map<String, Long> collect = Arrays.stream(
                str.toLowerCase()
                        .replaceAll("[^a-z\\s]", "")
                        .split(" ")
        ).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println(collect);

        List<Map.Entry<String, Long>> sorted = collect.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()).toList();

        System.out.println("Sorted list "+ sorted);
        List<Long> topFrequency = sorted.stream()
                .map(Map.Entry::getValue)
                .distinct()
                .limit(4)
                .toList();

        System.out.println(topFrequency);


        List<Map.Entry<String, Long>> finalList = sorted.stream().filter(x -> topFrequency.contains(x.getValue())).toList();

        System.out.println(finalList);

    }
}
