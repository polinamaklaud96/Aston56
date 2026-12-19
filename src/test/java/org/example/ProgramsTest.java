package org.example;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ProgramsTest {

    @Test
    public void testFactorial() {
        assertEquals(Programs.factorial(5), 120L);
        assertEquals(Programs.factorial(0), 1L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegativeNumber() {
        Programs.factorial(-5);
    }

    @Test
    public void testTriangleArea() {
        assertEquals(Programs.triangleArea(10, 5), 25.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTriangleAreaInvalidValues() {
        Programs.triangleArea(-10, 5);
    }

    @Test
    public void testAddition() {
        assertEquals(Programs.add(5, 3), 8);
    }

    @Test
    public void testSubtraction() {
        assertEquals(Programs.subtract(5, 3), 2);
    }

    @Test
    public void testMultiplication() {
        assertEquals(Programs.multiply(5, 3), 15);
    }

    @Test
    public void testDivision() {
        assertEquals(Programs.divide(10, 2), 5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        Programs.divide(10, 0);
    }

    @Test
    public void testCompare() {
        assertEquals(Programs.compare(5, 3), 1);
        assertEquals(Programs.compare(3, 5), -1);
        assertEquals(Programs.compare(5, 5), 0);
    }
}
