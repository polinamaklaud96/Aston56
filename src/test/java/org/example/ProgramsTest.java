
package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProgramsTest {

    @Test
    public void testFactorial() {
        assertEquals(120, Programs.factorial(5));
        assertEquals(1, Programs.factorial(0));
    }

    @Test
    public void testFactorialNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Programs.factorial(-5));
    }

    @Test
    public void testTriangleArea() {
        assertEquals(25.0, Programs.triangleArea(10, 5));
    }

    @Test
    public void testTriangleAreaInvalidValues() {
        assertThrows(IllegalArgumentException.class,
                () -> Programs.triangleArea(-10, 5));
    }

    @Test
    public void testAddition() {
        assertEquals(15, Programs.calculate(10, 5, '+'));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, Programs.calculate(10, 5, '-'));
    }

    @Test
    public void testMultiplication() {
        assertEquals(50, Programs.calculate(10, 5, '*'));
    }

    @Test
    public void testDivision() {
        assertEquals(2, Programs.calculate(10, 5, '/'));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> Programs.calculate(10, 0, '/'));
    }

    @Test
    public void testCompareNumbers() {
        assertEquals(1, Programs.compareNumbers(10, 5));
        assertEquals(-1, Programs.compareNumbers(5, 10));
        assertEquals(0, Programs.compareNumbers(5, 5));
    }
}
