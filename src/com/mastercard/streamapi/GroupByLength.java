package com.mastercard.streamapi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {

    public static void main(String[] args) {

        List<String> list = StreamUtils.getStringData();

        Map<Integer, List<String>> listMap = list.stream().collect(Collectors.groupingBy(x -> x.length()));

        System.out.println(listMap);


    }
}
