package com.example.DevopCIE2;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SimpleCalculatorTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputCapture;

    @BeforeEach
    void setUp() {
        outputCapture = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputCapture));
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private String runCalculatorWithInput(String simulatedUserInput) {
        System.setIn(new ByteArrayInputStream(simulatedUserInput.getBytes()));
        SimpleCalculator.main(new String[]{});
        return outputCapture.toString();
    }

    @Test
    void testAddition() {
        String output = runCalculatorWithInput("10\n+\n5\n");
        assertTrue(output.contains("10.00 + 5.00 = 15.00"));
    }

    @Test
    void testSubtraction() {
        String output = runCalculatorWithInput("10\n-\n4.5\n");
        assertTrue(output.contains("10.00 - 4.50 = 5.50"));
    }

    @Test
    void testMultiplication() {
        String output = runCalculatorWithInput("6\n*\n7\n");
        assertTrue(output.contains("6.00 * 7.00 = 42.00"));
    }

    @Test
    void testDivision() {
        String output = runCalculatorWithInput("5\n/\n2\n");
        assertTrue(output.contains("5.00 / 2.00 = 2.50"));
    }

    @Test
    void testDivisionByZero() {
        String output = runCalculatorWithInput("10\n/\n0\n");
        assertTrue(output.contains("Error: Cannot divide by zero."));
    }
}