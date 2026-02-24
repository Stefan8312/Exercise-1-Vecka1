package com.example.Exercise1.Vecka1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    private final int a = 1;
    private final int b = 2;


    @BeforeEach
    void setup_should_run_before_each_test() {
        calculator = new Calculator();
    }

    @Test
    void add_should_add_two_numbers() {
        int result = calculator.add(a, b);
        assertEquals(3, result);

    }

    @Test
    void subtract_should_subtract_two_numbers() {
        int result = calculator.subtract(a, b);
        assertEquals(-1, result);
    }

    @Test
    void multiply_should_multiply_two_numbers() {
        int result = calculator.multiply(a, b);
        assertEquals(2, result);

    }

    @Test
    void divide_should_divide_two_numbers() {
        int result = calculator.divide(a, b);
        assertEquals(0, result);

    }

    @Test
    void square_should_square_two_numbers() {
        int result = calculator.square(b, b);
        assertEquals(4, result);

    }

    @Test
    void power_should_power_two_numbers() {
        int result = calculator.power(b, b);
        assertEquals(4, result);
    }
}