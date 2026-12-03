package com.nayan.craft;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StringCalculatorTest {

    private final StringCalculator calculator = new StringCalculator();

    @Test
    void returnsZeroForEmptyString() {
        assertEquals(0, calculator.add(""));
    }

    @Test
    void returnsNumberForSingleValue() {
        assertEquals(5, calculator.add("5"));
    }

    @Test
    void returnsSumForTwoCommaSeparatedNumbers() {
        assertEquals(3, calculator.add("1,2"));
    }

    @Test
    void returnsSumForMultipleNumbers() {
        assertEquals(10, calculator.add("1,2,3,4"));
    }

    @Test
    void supportsNewlineBetweenNumbers() {
        assertEquals(6, calculator.add("1\n2,3"));
    }

    @Test
    void supportsSingleCharCustomDelimiter() {
        assertEquals(3, calculator.add("//;\n1;2"));
    }

    @Test
    void supportsMultiCharCustomDelimiter() {
        assertEquals(6, calculator.add("//[***]\n1***2***3"));
    }
}
