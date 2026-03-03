package com.mastercard.lambda;

public class ThreadCreation {

    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            extracted();
        });
        thread.start();
    }

    private static void extracted() {
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Calling thread method " + i + " times");
        }
    }
}
