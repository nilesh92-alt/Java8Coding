package com.mastercard.unaryoperator;

import java.util.function.BinaryOperator;

public class BinaryOperatorPrgm {
    public static void main(String[] args) {

        BinaryOperator<String> binaryOperator = String::concat;
        System.out.println(binaryOperator.apply("Nilesh", " Chokte"));

    }
}
