package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.*;

public class CountOccurancePrgm {

    public static void main(String[] args) {
        List<String> list = StreamUtils.getStringData();

        Map<String, Long> collect = list.stream().collect(groupingBy(Function.identity(), counting()));

        System.out.println(collect);

    }
}
