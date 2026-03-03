package com.mastercard.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStringStreamApi {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Nilesh", "Chokte","Advay","Vibha", "Anuja");
        System.out.println("Result "+ list.stream().collect(Collectors.joining(",")));

        StringBuffer stringBuffer = new StringBuffer();
        int count = 1;
        for(String value : list){
            stringBuffer.append(value);
            count++;
            if(count <= list.size()){
                stringBuffer.append(",");
            }
        }
        System.out.println("Buffer "+ stringBuffer);

    }
}
