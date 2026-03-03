package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PeekImpl {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(21, 12, 56, 96, 74, 74, 55, 88, 24, 56, 36, 48, 55);

        List<Integer> collect = StreamUtils.getList()
                .stream()
                .filter(x -> x % 2 == 0)
                .distinct()
                .peek(x -> System.out.println("Distinct value " + x))
                .sorted()
                .peek(x -> System.out.println("Sorted value " + x))
                .collect(Collectors.toList());
    }
}
