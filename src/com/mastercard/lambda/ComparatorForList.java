package com.mastercard.lambda;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparatorForList {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(25, 63, 78, 96, 1000);
        Collections.sort(list, (a, b) -> b - a);
        System.out.println("Final result " + list);

    }

}
