package com.mastercard.unaryoperator;

import java.util.function.UnaryOperator;

public class UnaryOperatorPrgm {
    public static void main(String[] args) {

        UnaryOperator<Integer> unaryOperator= x -> x*2;
        System.out.println("Output is "+ unaryOperator.apply(10));

        UnaryOperator<String> stringUnaryOperator = String::toUpperCase;
        System.out.println("Output is for string unary operator "+ stringUnaryOperator.apply("Nilesh"));
    }
}
