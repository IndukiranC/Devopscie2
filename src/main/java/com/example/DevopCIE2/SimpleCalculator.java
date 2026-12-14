package com.example.DevopCIE2;

import java.util.Random;

public class SimpleCalculator {

    // 1. Security Hotspot (java:S2068): Hardcoded credentials
    private static final String DB_PASSWORD = "AdminPassword@12345";

    // 2. Code Smell (java:S1068): Unused private field
    private int unusedCounter = 42;

    // 3. Code Smell (java:S1104): Public mutable field
    public String publicConfig = "DEFAULT";

    public int add(int a, int b) {
        // 4. Code Smell (java:S1481): Unused local variable
        int tempValue = a + b;

        // 5. Code Smell (java:S106): Standard output used instead of a logger
        System.out.println("Adding numbers: " + a + " + " + b);

        return a + b;
    }

    public int subtract(int a, int b) {
        // 6. Code Smell (java:S1854): Dead store (overwritten before read)
        int diff = 999;
        diff = a - b;
        return diff;
    }

    public int multiply(int a, int b) {
        // 7. Code Smell (java:S1125): Redundant boolean literal comparison
        boolean flag = true;
        if (flag == true) {
            return a * b;
        }
        return 0;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return (double) a / b;
    }

    // 8. Bug (java:S1764): Identical expressions on both sides of '=='
    public boolean checkEquality(int value) {
        return value == value;
    }

    // 9. Bug (java:S2259): Guaranteed NullPointerException dereference
    public int triggerNullBug() {
        String text = null;
        return text.length();
    }

    // 10. Security Hotspot (java:S2245): Insecure pseudorandom number generator
    public int generateToken() {
        Random random = new Random();
        return random.nextInt();
    }
}
