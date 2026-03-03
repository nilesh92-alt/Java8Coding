package com.mastercard.streamapi;

import java.time.LocalDate;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighestSpendingDay {
    public static void main(String[] args) {

        List<Transaction> transactionList = StreamUtils.getTransactionList();
        Map<LocalDate, Double> collect = transactionList
                .stream()
                .collect(Collectors.groupingBy(Transaction::getLocalDate, Collectors.summingDouble(Transaction::getAmount)));

        Map.Entry<LocalDate, Double> localDateDoubleEntry = collect.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow();
        System.out.println(localDateDoubleEntry);


    }
}
