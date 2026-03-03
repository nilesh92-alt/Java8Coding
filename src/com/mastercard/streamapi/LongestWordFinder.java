package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Stream;

public class LongestWordFinder {

    public static void main(String[] args) {

        String str = "The quick, brown fox jumped overthe the lazy dog!";

        String finalValue = Arrays.stream(
                str.toLowerCase()
                        .replaceAll("[^a-z\\s]", "")
                        .split(" ")).max(Comparator.comparing(String::length)).orElse("");

        System.out.println(finalValue);
    }

}