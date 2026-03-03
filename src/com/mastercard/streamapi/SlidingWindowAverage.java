package com.mastercard.streamapi;

import java.util.List;
import java.util.stream.IntStream;

public class SlidingWindowAverage {

    public static void main(String[] args) {

        List<Integer> smallNumberList = StreamUtils.getIntStreamList();


        //Manual Approach

        int window = 5;
        List<Integer> list = IntStream.range(0, (smallNumberList.size() - (window - 1)))
                .mapToObj(x -> (smallNumberList.get(x)
                        + smallNumberList.get(x + 1)
                        + smallNumberList.get(x + 2)
                        + smallNumberList.get(x + 3)
                        + smallNumberList.get(x + 4)) / window).toList();

        System.out.println(list);


        //Generic approach

        List<Double> finalList = IntStream.range(0, (smallNumberList.size() - (window - 1)))
                .mapToObj(i -> smallNumberList.subList(i, i + window))
                .map(x -> x.stream().mapToInt(xy -> xy).average().orElse(0.0)).toList();

        System.out.println(finalList);
    }
}
