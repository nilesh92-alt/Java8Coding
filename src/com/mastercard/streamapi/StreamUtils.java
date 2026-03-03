package com.mastercard.streamapi;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;


public class StreamUtils {

    public static List<Integer> getList() {
        return Arrays.asList(21, 12, 56, 96, 74, 74, 55, 88, 24, 56, 104, 99, 36, 48, 55);
    }

    public static List<Integer> getSmallNumberList() {
        return Arrays.asList(2, 3, 15, 6, 7, 4, 5, 8, 10, 9, 3, 12);
    }


    public static List<Integer> getIntStreamList() {
        return Arrays.asList(21, 34, 15, 64, 78, 54, 65, 98, 105, 96, 36, 12);
    }

    public static List<String> getStringData() {
        return Arrays.asList("Nilesh", "Vibha", "Anu", "Diwakarrao", "Advay", "nilesh", "Nilesh");
    }

    public static List<Employee> employeeList() {
        return Arrays.asList(
                new Employee(1, "Nilesh", 1000, Arrays.asList(7888, 5555)),
                new Employee(2, "Anuja", 5000, Arrays.asList(7588, 55558)),
                new Employee(3, "Advay", 4000, Arrays.asList(7668, 55565)),
                new Employee(4, "Vibha", 6000, Arrays.asList(7958, 55555))
        );
    }

    public static List<Employee> getEmpDeptList() {
        return Arrays.asList(
                new Employee(1, "Nilesh", 40000, "IT"),
                new Employee(2, "Advay", 150000, "BizOps"),
                new Employee(3, "Vibha", 60000, "HR"),
                new Employee(3, "11Vibha", 7000, "HR"),
                new Employee(4, "Anuja", 45000, "IT")
        );
    }

    public static List<Transaction> getTransactionList() {

        return Arrays.asList(
                new Transaction("t1", LocalDate.of(2026, 2, 15), 15000),
                new Transaction("t2", LocalDate.of(2026, 2, 10), 45000),
                new Transaction("t3", LocalDate.of(2026, 2, 15), 30000),
                new Transaction("t4", LocalDate.of(2026, 2, 9), 55000),
                new Transaction("t5", LocalDate.of(2026, 2, 11), 20000)
        );
    }

    public static List<Employee> getEmpWithMultipleDept() {
        return Arrays.asList(
                new Employee(1, "Nilesh", 40000, "IT"),
                new Employee(2, "Nilesh", 50000, "Bizops"),
                new Employee(3, "Nilesh", 50000, "Manager"),
                new Employee(4, "Advay", 150000, "BizOps"),
                new Employee(5, "Vibha", 60000, "HR"),
                new Employee(6, "Vibha", 60000, "IT"),
                new Employee(7, "Vibha", 7000, "HR"),
                new Employee(8, "Anuja", 45000, "IT")
        );
    }
}
