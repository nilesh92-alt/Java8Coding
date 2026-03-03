package com.mastercard.functionalinterface;

import java.util.function.Function;

public class FunctionAndThenImpl {

    public static void main(String[] args) {

        Function<String, String> function1 = s1 -> s1.toUpperCase();
        Function<String, String> function2 = s2 -> s2.substring(0, 3);
        Function<String, String> function3 = s3 -> s3.toLowerCase();

        System.out.println(function1.andThen(function2).apply("nilesh"));
        System.out.println(function2.andThen(function1).apply("Advay"));
        System.out.println(function1.andThen(function2).andThen(function3).apply("Vibha"));

    }
}
