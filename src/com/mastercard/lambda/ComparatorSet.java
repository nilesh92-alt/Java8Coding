package com.mastercard.lambda;

import java.util.Set;
import java.util.TreeSet;

public class ComparatorSet {
    public static void main(String[] args) {

        Set<Integer> setObject = new TreeSet<>((a, b) -> b - a);
        setObject.add(10);
        setObject.add(21);
        setObject.add(48);
        setObject.add(17);
        setObject.add(57);
        System.out.println(setObject);
    }
}
