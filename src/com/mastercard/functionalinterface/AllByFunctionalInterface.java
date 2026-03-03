package com.mastercard.functionalinterface;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class AllByFunctionalInterface {
    public static void main(String[] args) {

        //BiPredicate

        BiPredicate<Integer, Integer> biPredicate = (x, y) -> x % 2 == 0 || y % 2 == 0;
        System.out.println("========================================================================");
        System.out.println("BiPredicate Output"+biPredicate.test(9, 15));
        System.out.println("========================================================================");

        // Bi-Function
        BiFunction<Integer, Integer, Integer> biFunction = Integer::sum;
        System.out.println("BiFuction output  " + biFunction.apply(10, 20));
        System.out.println("========================================================================");

        // bi-Consumer
        BiConsumer<Integer, Integer> biConsumer = (x, y) -> System.out.println("BiConsumer output is " + x * y);
        biConsumer.accept(10, 20);

    }
}
