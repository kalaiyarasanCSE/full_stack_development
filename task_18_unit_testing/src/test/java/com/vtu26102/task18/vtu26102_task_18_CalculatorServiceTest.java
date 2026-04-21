// Task 18: Unit Testing | Aim: JUnit 5 test cases for CalculatorService
package com.vtu26102.task18;

import com.vtu26102.task18.service.vtu26102_task_18_CalculatorService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Service Unit Tests")
class vtu26102_task_18_CalculatorServiceTest {

    private vtu26102_task_18_CalculatorService calculator;

    @BeforeEach
    void setUp() {
        calculator = new vtu26102_task_18_CalculatorService();
    }

    @Test
    @DisplayName("Test addition of two positive numbers")
    void testAdd() {
        assertEquals(10, calculator.add(4, 6));
        assertEquals(0, calculator.add(-5, 5));
    }

    @Test
    @DisplayName("Test subtraction")
    void testSubtract() {
        assertEquals(4, calculator.subtract(10, 6));
        assertEquals(-1, calculator.subtract(5, 6));
    }

    @Test
    @DisplayName("Test multiplication")
    void testMultiply() {
        assertEquals(20, calculator.multiply(4, 5));
        assertEquals(0, calculator.multiply(0, 100));
    }

    @Test
    @DisplayName("Test division")
    void testDivide() {
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    @DisplayName("Test division by zero throws exception")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    @DisplayName("Test prime number detection")
    void testIsPrime() {
        assertTrue(calculator.isPrime(7));
        assertTrue(calculator.isPrime(13));
        assertFalse(calculator.isPrime(1));
        assertFalse(calculator.isPrime(9));
    }
}
