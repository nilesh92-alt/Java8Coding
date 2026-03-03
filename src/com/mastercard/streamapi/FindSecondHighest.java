package com.mastercard.streamapi;

import java.time.Duration;
import java.time.Instant;

public class FindSecondHighest {
    public static void main(String[] args) {

//        long startTime = System.currentTimeMillis();
        Instant start = Instant.now();
        Integer value = StreamUtils
                .getList()
                .parallelStream()
                .sorted((a, b) -> b - a)
                .skip(1)
                .findFirst()
                .orElse(0);

        Instant end = Instant.now();
        System.out.println(Duration.between(start, end).toMillis());
//        System.out.println("Processing time "+ (System.currentTimeMillis() - startTime));
        System.out.println("result "+ value);
    }
}
