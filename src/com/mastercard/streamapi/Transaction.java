package com.mastercard.streamapi;

import java.time.LocalDate;

public class Transaction {

    private String id;
    private LocalDate localDate;
    private double amount;

    public Transaction(String id, LocalDate localDate, double amount) {
        this.id = id;
        this.localDate = localDate;
        this.amount = amount;
    }


    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", localDate=" + localDate +
                ", amount=" + amount +
                '}';
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }


}
