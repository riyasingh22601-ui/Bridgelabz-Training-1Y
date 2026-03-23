package com.abstraction;

import java.util.function.Function;

public class LengthChecker {

    public static void main(String[] args) {

        LengthChecker obj = new LengthChecker();

        obj.checkLength("Hello");
        obj.checkLength("This is a very long message");
    }

    public void checkLength(String message) {

        Function<String, Integer> getLength = str -> str.length();

        int length = getLength.apply(message);

        if (length > 10) {
            System.out.println("Message exceeds limit: " + message);
        } else {
            System.out.println("Message is within limit: " + message);
        }
    }
}
