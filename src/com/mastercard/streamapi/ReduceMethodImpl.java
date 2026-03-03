package com.mastercard.streamapi;

import java.util.List;
import java.util.stream.Stream;

public class ReduceMethodImpl {

    public static void main(String[] args) {
        List<Integer> list = StreamUtils.getSmallNumberList();

        System.out.println("Final sum using reduce " +list
                .stream()
                .filter(x -> x%2 == 0)
                .reduce(Integer::sum).get());

        System.out.println("Final sum using map " +list
                .stream()
                .filter(x -> x%2 == 0)
                .mapToInt(x -> x)
                .sum());
        int sum = list.stream().mapToInt(x -> x).sum();
        System.out.println("Sum is " + sum);

        Integer reduceSum = list.stream().reduce(0, (a, b) -> a + b);

        System.out.println("Reduce sum is " + reduceSum);

        System.out.println("Method reference reduce sum is " + list.stream().reduce(Integer::sum).get());

        System.out.println("Find greater value using reduce " + list.stream().reduce(0 , (a,b) -> a > b ? a : b));
        System.out.println("Find greater value using reduce method reference " + list.stream().reduce(Integer::max));

         Stream<Integer> iterate = Stream.iterate(0, x -> x + 2).limit(50);
        iterate.forEach(System.out::println);

        System.out.println("Final sum using reduce " +list
                .stream()
                .filter(x -> x%2 == 0)
                .reduce(Integer::sum));

        System.out.println("Final sum using map " +list
                .stream()
                .filter(x -> x%2 == 0)
                .mapToInt(x -> x)
                .sum());
    }
}
