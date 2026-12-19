
package org.example;

public class Programs {

    public static long factorial(int number) {
        if (number < 0 || number > 20) {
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

    public static int calculate(int a, int b, char operation) {
        switch (operation) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static int compareNumbers(int a, int b) {
        return Integer.compare(a, b);
    }
}

