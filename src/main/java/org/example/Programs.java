package org.example;

public class Programs {

    public static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException();
        }

        long result = 1;

        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }

    public static double triangleArea(double base, double height) {
        if (base <= 0 || height <= 0) {
            throw new IllegalArgumentException();
        }

        return base * height / 2;
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static int compare(int a, int b) {
        return Integer.compare(a, b);
    }
}