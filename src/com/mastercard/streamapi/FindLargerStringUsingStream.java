package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindLargerStringUsingStream {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Nilesh","Chokte", "Diwakarrao");

        System.out.println("Output " +list.stream().reduce((a, b) -> a.length() > b.length() ? a : b).get());

        System.out.println("output " +list.stream()
                .max(Comparator.comparing(String::length)).get());


    }
}
