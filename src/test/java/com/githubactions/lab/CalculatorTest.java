package com.githubactions.lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    public void testAddition(){
        int result = calculator.add(10,5);

        assertEquals(15,result);
    }

    @Test
    public void testSubtraction() {
        int result = calculator.subtract(10, 5);

        assertEquals(5, result);
    }

    @Test
    public void testMultiplication() {
        int result = calculator.multiply(10, 5);

        assertEquals(50, result);
    }
}
