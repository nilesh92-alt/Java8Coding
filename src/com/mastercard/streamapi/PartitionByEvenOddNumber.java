package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PartitionByEvenOddNumber {
    public static void main(String[] args) {

        Map<Boolean, List<Integer>> booleanListMap = StreamUtils.getSmallNumberList()
                .stream().collect(Collectors.partitioningBy(x -> x % 2 == 0));
        System.out.println("Even number list " + booleanListMap.get(true));
        System.out.println("Odd number list " + booleanListMap.get(false));
    }
}
