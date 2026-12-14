
package com.example.maven_github_demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    GradeCalculator calculator = new GradeCalculator();

    @Test
    public void testAdd() {
        assertEquals(10, calculator.add(5, 5));
    }

    @Test
    public void testSubtract() {
        assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    public void testMultiply() {
        assertEquals(25, calculator.multiply(5, 5));
    }

    @Test
    public void testDivide() {
        assertEquals(5, calculator.divide(25, 5));
    }
}
