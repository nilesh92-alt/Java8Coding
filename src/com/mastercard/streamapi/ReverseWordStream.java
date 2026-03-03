package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseWordStream {
    public static void main(String[] args) {
        String str = "Java is object orient Language";

        //using stringBuffer
        String collect = Arrays.stream(
                        str.split(" ")
                ).map(word -> new StringBuffer(word).reverse())
                .collect(Collectors.joining(" "));
        System.out.println(collect);

        //using reduce method
        String usingReduceMethod = Arrays.stream(
                        str.split(" ")
                ).map(word -> Arrays.stream(word.split("")).reduce("", (rev, ch) -> ch + rev))
                .collect(Collectors.joining(" "));
        System.out.println(usingReduceMethod);

    }
}
