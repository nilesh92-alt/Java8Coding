package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.List;

public class AllMatchMethodPrgm {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 5, 8, 3, 6);

        System.out.println("Does list contain any negative number " + list.stream().allMatch( x -> x > -1));

    }
}
