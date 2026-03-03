package com.mastercard.functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerImpl {
    public static void main(String[] args) {

        Consumer<List<Integer>> consumerList1 = list1 -> {
            list1.stream().map(x -> (x + 100)).forEach(System.out::println);
        };

        Consumer<List<Integer>> consumerList2 = list2 -> {
            for(Integer value: list2){
                System.out.println(value -50);
            }
        };


//        consumerList1.accept(Arrays.asList(1, 2, 3, 4, 5));

        //using andThen method

        Consumer<List<Integer>> listConsumer = consumerList1.andThen(consumerList2);
        listConsumer.accept(Arrays.asList(1, 2, 3, 4, 5));
    }
}
