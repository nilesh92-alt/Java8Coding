package com.mastercard.functionalinterface;

import java.util.function.Supplier;

public class SupplierImpl {

    public static void main(String[] args) {
        Supplier<Integer> supplier = () -> 100;

        System.out.println(supplier.get());

    }
}
